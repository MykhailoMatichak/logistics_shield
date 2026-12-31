CREATE TABLE IF NOT EXISTS warehouse_stock
(
    id           UUID PRIMARY KEY,
    warehouse_id UUID    NOT NULL,
    item_id      UUID    NOT NULL,
    quantity     INTEGER NOT NULL CHECK (quantity > 0),

    CONSTRAINT fk_warehouse_stock_warehouse
    FOREIGN KEY (warehouse_id) REFERENCES warehouse (id),
    CONSTRAINT fk_warehouse_stock_item
    FOREIGN KEY (item_id) REFERENCES item (id),
    CONSTRAINT uq_warehouse_stock_item_warehouse
    UNIQUE (warehouse_id, item_id)
    );