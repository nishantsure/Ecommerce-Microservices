CREATE TABLE IF NOT EXISTS public.users
(
    id uuid NOT NULL,
    auth_user_id uuid NOT NULL,
    first_name character varying(100) COLLATE pg_catalog."default",
    last_name character varying(100) COLLATE pg_catalog."default",
    phone character varying(20) COLLATE pg_catalog."default",
    status character varying(50) COLLATE pg_catalog."default" DEFAULT 'ACTIVE'::character varying,
    created_at timestamp without time zone DEFAULT CURRENT_TIMESTAMP,
    created_by uuid,
    updated_at timestamp without time zone,
    updated_by uuid,
    CONSTRAINT users_pkey PRIMARY KEY (id)
);


CREATE TABLE IF NOT EXISTS public.addresses
(
    id uuid NOT NULL,
    user_id uuid NOT NULL,
    type character varying(20) COLLATE pg_catalog."default",
    address_line1 text COLLATE pg_catalog."default",
    city character varying(100) COLLATE pg_catalog."default",
    state character varying(100) COLLATE pg_catalog."default",
    zip_code character varying(20) COLLATE pg_catalog."default",
    is_default boolean DEFAULT false,
    created_at timestamp without time zone DEFAULT CURRENT_TIMESTAMP,
    created_by uuid,
    status boolean DEFAULT true,
    updated_at timestamp without time zone,
    updated_by uuid,
    CONSTRAINT addresses_pkey PRIMARY KEY (id),
    CONSTRAINT fk_addresses_user FOREIGN KEY (user_id)
        REFERENCES public.users (id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
);