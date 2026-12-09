
erDiagram
    ESTACOES ||--o{ ATMS : possui
    MODELOS_ATMS ||--o{ ATMS : classifica
    MODELOS_ATMS ||--o{ MODELO_PROBLEMA : possui
    PROBLEMAS ||--o{ MODELO_PROBLEMA : associado

    ESTACOES {
        int id PK
        varchar nome
    }

    ATMS {
        int id PK
        varchar numero
        int estacao_id FK
        int modelo_id FK
    }

    MODELOS_ATMS {
        int id PK
        varchar nome
    }

    PROBLEMAS {
        int id PK
        varchar categoria
        varchar descricao
        varchar tratativa
        boolean escalonado
    }

    MODELO_PROBLEMA {
        int id PK
        int modelo_id FK
        int problema_id FK
    }
