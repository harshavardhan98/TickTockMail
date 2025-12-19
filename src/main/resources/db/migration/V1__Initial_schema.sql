-- Create domains table
CREATE TABLE domains (
    id BIGSERIAL PRIMARY KEY,
    domain_name VARCHAR(255) NOT NULL UNIQUE,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    max_addresses_per_domain INTEGER,
    created_at TIMESTAMP NOT NULL
);

CREATE INDEX idx_domains_domain_name ON domains(domain_name);
CREATE INDEX idx_domains_is_active ON domains(is_active);

-- Create disposable_addresses table
CREATE TABLE disposable_addresses (
    id BIGSERIAL PRIMARY KEY,
    email_address VARCHAR(255) NOT NULL UNIQUE,
    domain VARCHAR(255) NOT NULL,
    local_part VARCHAR(255) NOT NULL,
    created_at TIMESTAMP NOT NULL,
    expires_at TIMESTAMP NOT NULL,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    access_token VARCHAR(255) NOT NULL UNIQUE,
    email_count INTEGER NOT NULL DEFAULT 0
);

CREATE INDEX idx_email_address ON disposable_addresses(email_address);
CREATE INDEX idx_expires_at ON disposable_addresses(expires_at);
CREATE INDEX idx_domain ON disposable_addresses(domain);
CREATE INDEX idx_access_token ON disposable_addresses(access_token);
CREATE INDEX idx_is_active ON disposable_addresses(is_active);

-- Create emails table
CREATE TABLE emails (
    id BIGSERIAL PRIMARY KEY,
    disposable_address_id BIGINT NOT NULL,
    message_id VARCHAR(255) NOT NULL UNIQUE,
    from_address VARCHAR(255) NOT NULL,
    to_address VARCHAR(255) NOT NULL,
    subject VARCHAR(500),
    body_text TEXT,
    body_html TEXT,
    received_at TIMESTAMP NOT NULL,
    expires_at TIMESTAMP NOT NULL,
    attachments_count INTEGER NOT NULL DEFAULT 0,
    size_bytes BIGINT NOT NULL DEFAULT 0,
    CONSTRAINT fk_email_disposable_address 
        FOREIGN KEY (disposable_address_id) 
        REFERENCES disposable_addresses(id) 
        ON DELETE CASCADE
);

CREATE INDEX idx_disposable_address_id ON emails(disposable_address_id);
CREATE INDEX idx_received_at ON emails(received_at);
CREATE INDEX idx_expires_at_email ON emails(expires_at);
CREATE INDEX idx_message_id ON emails(message_id);

-- Create email_attachments table
CREATE TABLE email_attachments (
    id BIGSERIAL PRIMARY KEY,
    email_id BIGINT NOT NULL,
    filename VARCHAR(500) NOT NULL,
    content_type VARCHAR(255),
    size_bytes BIGINT NOT NULL,
    storage_path VARCHAR(1000) NOT NULL,
    created_at TIMESTAMP NOT NULL,
    CONSTRAINT fk_attachment_email 
        FOREIGN KEY (email_id) 
        REFERENCES emails(id) 
        ON DELETE CASCADE
);

CREATE INDEX idx_attachment_email_id ON email_attachments(email_id);

-- Insert default domain
INSERT INTO domains (domain_name, is_active, max_addresses_per_domain, created_at)
VALUES ('temp.ticktockmail.com', TRUE, NULL, (NOW() AT TIME ZONE 'UTC'));

INSERT INTO domains (domain_name, is_active, max_addresses_per_domain, created_at)
VALUES ('test.ticktockmail.com', TRUE, NULL, (NOW() AT TIME ZONE 'UTC'));

