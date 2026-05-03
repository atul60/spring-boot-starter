DROP TABLE IF EXISTS widget CASCADE;
DROP TABLE IF EXISTS widgets CASCADE;

DROP SEQUENCE IF EXISTS widget_id_seq CASCADE;

CREATE SEQUENCE widget_id_seq
    INCREMENT 1
    MINVALUE 1
    MAXVALUE 999999999999
    CACHE 1;

CREATE TABLE widget (
    id bigint DEFAULT nextval('widget_id_seq') NOT NULL,
    name text,
    purpose text,
    CONSTRAINT widgets_pkey PRIMARY KEY (id)
);
