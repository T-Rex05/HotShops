package com.example.hotaccount.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.bean.copier.CopyOptions;
import cn.hutool.json.JSONUtil;

import com.example.hotaccount.enums.DataSourceEnum;
import com.example.hotaccount.entity.ESHistoricalHotMerchantAccount;
import com.example.hotaccount.model.HotAccountBO;
import org.apache.http.HttpHost;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.client.CredentialsProvider;
import org.apache.http.impl.client.BasicCredentialsProvider;
import org.elasticsearch.action.index.IndexRequest;
import org.elasticsearch.action.search.SearchRequest;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.action.support.WriteRequest;
import org.elasticsearch.action.update.UpdateRequest;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestClient;
import org.elasticsearch.client.RestClientBuilder;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.common.unit.TimeValue;
import org.elasticsearch.common.xcontent.XContentType;
import org.elasticsearch.index.query.QueryBuilders;
import org.elasticsearch.index.query.TermQueryBuilder;
import org.elasticsearch.search.SearchHit;
import org.elasticsearch.search.SearchHits;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import static org.apache.http.auth.AuthScope.ANY;

/**
 * @author huahai
 */
@Service
public class EsHistoricalHandleServiceImpl extends HistoricalHandleServiceImpl {

    private static RestHighLevelClient client;

    static {
        List<HttpHost> httpHosts = new ArrayList<>();
        //填充数据
        httpHosts.add(new HttpHost("172.26.17.11", 9200));
        httpHosts.add(new HttpHost("172.26.17.11", 9201));
        httpHosts.add(new HttpHost("172.26.17.11", 9202));
        //填充host节点
        RestClientBuilder builder = RestClient.builder(httpHosts.toArray(new HttpHost[0]));

        builder.setRequestConfigCallback(requestConfigBuilder -> {
            requestConfigBuilder.setConnectTimeout(1000);
            requestConfigBuilder.setSocketTimeout(1000);
            requestConfigBuilder.setConnectionRequestTimeout(1000);
            return requestConfigBuilder;
        });

        //填充用户名密码
        final CredentialsProvider credentialsProvider = new BasicCredentialsProvider();
        credentialsProvider.setCredentials(ANY,
                new UsernamePasswordCredentials("userName", "password"));

        builder.setHttpClientConfigCallback(httpClientBuilder -> {
            httpClientBuilder.setMaxConnTotal(30);
            httpClientBuilder.setMaxConnPerRoute(30);
            httpClientBuilder.setDefaultCredentialsProvider(credentialsProvider);
            return httpClientBuilder;
        });

        client = new RestHighLevelClient(builder);
    }

    @Override
    public DataSourceEnum dataSource() {
        return DataSourceEnum.ES_HOT_ACCOUNT_HISTORICAL;
    }

    @Override
    public boolean save(HotAccountBO hotAccountBO) {
        ESHistoricalHotMerchantAccount esHistoricalHotMerchantAccount = new ESHistoricalHotMerchantAccount();
        BeanUtil.copyProperties(hotAccountBO, esHistoricalHotMerchantAccount);
        esHistoricalHotMerchantAccount.setId(UUID.randomUUID().toString());

        try {
            IndexRequest source = new IndexRequest(esHistoricalHotMerchantAccount.indexName(), "_doc").id(esHistoricalHotMerchantAccount.getId())
                    .source(JSONUtil.toJsonStr(esHistoricalHotMerchantAccount), XContentType.JSON);
            client.index(source, RequestOptions.DEFAULT);
        } catch (Exception e) {
        }

        return true;
    }

    @Override
    public boolean update(HotAccountBO hotAccountBO) {
        this.save(hotAccountBO);
        return true;
    }
} 