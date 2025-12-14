CREATE TABLE active_hot_merchant_accounts
(
    id                 INT PRIMARY KEY,
    merchant_id        VARCHAR(255) NOT NULL,
    merchant_name      VARCHAR(255),
    category           VARCHAR(255),
    total_transactions INT,
    interval           INT,
    last_active        TIMESTAMP,
    risk_score         INT,
    created_at         TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at         TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    UNIQUE INDEX              idx_merchant_id (merchant_id),
    INDEX              idx_last_active (last_active),
    INDEX              idx_risk_score (risk_score)
); 