--
-- PostgreSQL database dump
--

\restrict nlAbeeZmj9sqt5G6TMWjhA1W1xikjjTAmMN0loHN7jC3LHqCsOZoQfDceyf2Zvy

-- Dumped from database version 17.7
-- Dumped by pg_dump version 17.7

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- Name: client; Type: TABLE; Schema: public; Owner: maratsirery
--

CREATE TABLE public.client (
    numtel character varying(15) NOT NULL,
    nom character varying(80) NOT NULL,
    sexe character varying(7) NOT NULL,
    age integer NOT NULL,
    solde integer DEFAULT 0 NOT NULL,
    mail character varying(80) NOT NULL,
    CONSTRAINT client_age_check CHECK ((age >= 18)),
    CONSTRAINT client_sexe_check CHECK (((sexe)::text = ANY ((ARRAY['Male'::character varying, 'Femelle'::character varying])::text[]))),
    CONSTRAINT client_solde_check CHECK ((solde >= 0))
);


ALTER TABLE public.client OWNER TO maratsirery;

--
-- Name: envoi; Type: TABLE; Schema: public; Owner: maratsirery
--

CREATE TABLE public.envoi (
    idenv character varying(10) NOT NULL,
    numenvoyeur character varying(15) NOT NULL,
    numrecepteur character varying(15) NOT NULL,
    idfraisenvoi character varying(10) NOT NULL,
    montant integer NOT NULL,
    date timestamp without time zone DEFAULT now() NOT NULL,
    payer_frais_retrait boolean DEFAULT false NOT NULL,
    raison character varying(255),
    CONSTRAINT chk_envoi_diff CHECK (((numenvoyeur)::text <> (numrecepteur)::text)),
    CONSTRAINT envoi_montant_check CHECK ((montant > 0))
);


ALTER TABLE public.envoi OWNER TO maratsirery;

--
-- Name: frais_envoi; Type: TABLE; Schema: public; Owner: maratsirery
--

CREATE TABLE public.frais_envoi (
    idfraisenvoi character varying(10) NOT NULL,
    montant1 integer NOT NULL,
    montant2 integer NOT NULL,
    frais_env integer NOT NULL,
    CONSTRAINT chk_tranches_env CHECK ((montant2 > montant1)),
    CONSTRAINT frais_envoi_frais_env_check CHECK ((frais_env >= 0)),
    CONSTRAINT frais_envoi_montant1_check CHECK ((montant1 >= 0)),
    CONSTRAINT frais_envoi_montant2_check CHECK ((montant2 > 0))
);


ALTER TABLE public.frais_envoi OWNER TO maratsirery;

--
-- Name: frais_recep; Type: TABLE; Schema: public; Owner: maratsirery
--

CREATE TABLE public.frais_recep (
    idfraisrec character varying(10) NOT NULL,
    montant1r integer NOT NULL,
    montant2r integer NOT NULL,
    frais_rec integer NOT NULL,
    CONSTRAINT chk_tranches_rec CHECK ((montant2r > montant1r)),
    CONSTRAINT frais_recep_frais_rec_check CHECK ((frais_rec >= 0)),
    CONSTRAINT frais_recep_montant1r_check CHECK ((montant1r >= 0)),
    CONSTRAINT frais_recep_montant2r_check CHECK ((montant2r > 0))
);


ALTER TABLE public.frais_recep OWNER TO maratsirery;

--
-- Name: retrait; Type: TABLE; Schema: public; Owner: maratsirery
--

CREATE TABLE public.retrait (
    idret character varying(10) NOT NULL,
    numtel character varying(10) NOT NULL,
    idfraisrec character varying(10) NOT NULL,
    montant integer NOT NULL,
    dateret timestamp without time zone DEFAULT now() NOT NULL,
    CONSTRAINT retrait_montant_check CHECK ((montant > 0))
);


ALTER TABLE public.retrait OWNER TO maratsirery;

--
-- Data for Name: client; Type: TABLE DATA; Schema: public; Owner: maratsirery
--

COPY public.client (numtel, nom, sexe, age, solde, mail) FROM stdin;
\.


--
-- Data for Name: envoi; Type: TABLE DATA; Schema: public; Owner: maratsirery
--

COPY public.envoi (idenv, numenvoyeur, numrecepteur, idfraisenvoi, montant, date, payer_frais_retrait, raison) FROM stdin;
\.


--
-- Data for Name: frais_envoi; Type: TABLE DATA; Schema: public; Owner: maratsirery
--

COPY public.frais_envoi (idfraisenvoi, montant1, montant2, frais_env) FROM stdin;
\.


--
-- Data for Name: frais_recep; Type: TABLE DATA; Schema: public; Owner: maratsirery
--

COPY public.frais_recep (idfraisrec, montant1r, montant2r, frais_rec) FROM stdin;
\.


--
-- Data for Name: retrait; Type: TABLE DATA; Schema: public; Owner: maratsirery
--

COPY public.retrait (idret, numtel, idfraisrec, montant, dateret) FROM stdin;
\.


--
-- Name: client client_mail_key; Type: CONSTRAINT; Schema: public; Owner: maratsirery
--

ALTER TABLE ONLY public.client
    ADD CONSTRAINT client_mail_key UNIQUE (mail);


--
-- Name: client pk_client; Type: CONSTRAINT; Schema: public; Owner: maratsirery
--

ALTER TABLE ONLY public.client
    ADD CONSTRAINT pk_client PRIMARY KEY (numtel);


--
-- Name: envoi pk_envoi; Type: CONSTRAINT; Schema: public; Owner: maratsirery
--

ALTER TABLE ONLY public.envoi
    ADD CONSTRAINT pk_envoi PRIMARY KEY (idenv);


--
-- Name: frais_envoi pk_frais_envoi; Type: CONSTRAINT; Schema: public; Owner: maratsirery
--

ALTER TABLE ONLY public.frais_envoi
    ADD CONSTRAINT pk_frais_envoi PRIMARY KEY (idfraisenvoi);


--
-- Name: frais_recep pk_frais_recep; Type: CONSTRAINT; Schema: public; Owner: maratsirery
--

ALTER TABLE ONLY public.frais_recep
    ADD CONSTRAINT pk_frais_recep PRIMARY KEY (idfraisrec);


--
-- Name: retrait pk_retrait; Type: CONSTRAINT; Schema: public; Owner: maratsirery
--

ALTER TABLE ONLY public.retrait
    ADD CONSTRAINT pk_retrait PRIMARY KEY (idret);


--
-- Name: envoi fk_envoi_envoyeur; Type: FK CONSTRAINT; Schema: public; Owner: maratsirery
--

ALTER TABLE ONLY public.envoi
    ADD CONSTRAINT fk_envoi_envoyeur FOREIGN KEY (numenvoyeur) REFERENCES public.client(numtel) ON UPDATE CASCADE ON DELETE RESTRICT;


--
-- Name: envoi fk_envoi_frais; Type: FK CONSTRAINT; Schema: public; Owner: maratsirery
--

ALTER TABLE ONLY public.envoi
    ADD CONSTRAINT fk_envoi_frais FOREIGN KEY (idfraisenvoi) REFERENCES public.frais_envoi(idfraisenvoi) ON UPDATE CASCADE ON DELETE RESTRICT;


--
-- Name: envoi fk_envoi_recepteur; Type: FK CONSTRAINT; Schema: public; Owner: maratsirery
--

ALTER TABLE ONLY public.envoi
    ADD CONSTRAINT fk_envoi_recepteur FOREIGN KEY (numrecepteur) REFERENCES public.client(numtel) ON UPDATE CASCADE ON DELETE RESTRICT;


--
-- Name: retrait fk_retrait_client; Type: FK CONSTRAINT; Schema: public; Owner: maratsirery
--

ALTER TABLE ONLY public.retrait
    ADD CONSTRAINT fk_retrait_client FOREIGN KEY (numtel) REFERENCES public.client(numtel) ON UPDATE CASCADE ON DELETE RESTRICT;


--
-- Name: retrait fk_retrait_frais; Type: FK CONSTRAINT; Schema: public; Owner: maratsirery
--

ALTER TABLE ONLY public.retrait
    ADD CONSTRAINT fk_retrait_frais FOREIGN KEY (idfraisrec) REFERENCES public.frais_recep(idfraisrec) ON UPDATE CASCADE ON DELETE RESTRICT;


--
-- PostgreSQL database dump complete
--

\unrestrict nlAbeeZmj9sqt5G6TMWjhA1W1xikjjTAmMN0loHN7jC3LHqCsOZoQfDceyf2Zvy

