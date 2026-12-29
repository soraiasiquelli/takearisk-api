package com.soraia.takearisk.models;

import jakarta.persistence.Enumerated;

public enum StatusProposta{

    PENDENTE,
    EM_ANALISE,
    APROVADA,
    REPROVADA,
    REVISAO_MANUAL,
    CANCELADA
}
