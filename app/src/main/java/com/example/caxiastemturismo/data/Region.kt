package com.example.caxiastemturismo.data

import androidx.annotation.DrawableRes
import com.example.caxiastemturismo.R

enum class Region(@DrawableRes val imageRes: Int) {
    CENTRO(R.drawable.restaurante_da_maria),
    SANTA_LUCIA_VILA_OLIVA(R.drawable.parque_da_cidade),
    FORQUETA_E_REGIAO(R.drawable.bar_do_ze),
    FAZENDA_SOUZA_VILA_SECA(R.drawable.app_background),
    TERCEIRA_LEGUA(R.drawable.hotel_aconchego),
    GALOPOLIS_E_REGIAO(R.drawable.app_background),
    CRIUVA(R.drawable.app_background),
    TURISMO_RELIGIOSO(R.drawable.app_background),
    AGENCIA_TURISMO(R.drawable.app_background),
    AGENTES_TURISMO(R.drawable.app_background),
    TRANSPORTADORES_TURISTICOS(R.drawable.app_background)
}
