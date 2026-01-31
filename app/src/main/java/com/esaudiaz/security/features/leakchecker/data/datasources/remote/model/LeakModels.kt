package com.esaudiaz.security.features.leakchecker.data.datasources.remote.model

import com.google.gson.annotations.SerializedName

data class LeakResponse(
    @SerializedName("email")
    val email: String,
    @SerializedName("validity")
    val validity: Boolean,
    @SerializedName("domain")
    val domain: String,
    @SerializedName("domain_type")
    val domainType: String,
    @SerializedName("categorization")
    val categorization: Categorization
)

data class Categorization(
    @SerializedName("disposable")
    val disposable: Boolean,
    @SerializedName("personal")
    val personal: Boolean,
    @SerializedName("professional")
    val professional: Boolean
)
