package com.example.caxiastemturismo.data

import com.example.caxiastemturismo.R

class SampleData {
    // Antes havia uma lista de imagens e helper para escolher imagens aleatorias;
    // revertido: não atribuímos imagens por padrão para preservar os valores originais.

    val allEstablishments: List<Establishment> = listOf(
        Establishment(
            name = "Restaurante da Maria",
            description = "Comida caseira feita com amor.",
            address = "Rua das Flores, 123",
            phone = "(54) 1234-5678",
            whatsapp = "54991234567",
            website = "https://www.restaurantedamaria.com.br",
            region = Region.CENTRO,
            images = emptyList()
        ),
        Establishment(
            name = "Hotel Aconchego",
            description = "O seu lar longe de casa.",
            address = "Av. Principal, 456",
            phone = "(54) 9876-5432",
            whatsapp = "54988776655",
            region = Region.CENTRO,
            images = emptyList()
        ),
        Establishment(
            name = "Parque da Cidade",
            description = "Área verde para lazer e esportes.",
            address = "Rua do Parque, s/n",
            phone = "(54) 5555-5555",
            whatsapp = "54993332211",
            region = Region.SANTA_LUCIA_VILA_OLIVA,
            images = emptyList()
        ),
        Establishment(
            name = "Café Forqueta",
            description = "Cafés e lanches típicos da região.",
            address = "Rua Forqueta, 10",
            phone = "(54) 2222-3333",
            whatsapp = "54991230000",
            region = Region.FORQUETA_E_REGIAO,
            images = emptyList()
        ),
        Establishment(
            name = "Sítio Fazenda Souza",
            description = "Turismo rural com passeios e pescaria.",
            address = "Estrada Fazenda Souza, km 12",
            phone = "(54) 4444-1111",
            whatsapp = "54999888777",
            region = Region.FAZENDA_SOUZA_VILA_SECA,
            images = emptyList()
        ),
        Establishment(
            name = "Casa da Terceira Legua",
            description = "Centro cultural e de eventos.",
            address = "Praça da Legua, 1",
            phone = "(54) 6666-7777",
            whatsapp = "54991111222",
            region = Region.TERCEIRA_LEGUA,
            images = emptyList()
        ),
        Establishment(
            name = "Rancho Galópolis",
            description = "Passeios a cavalo e hospedagem.",
            address = "R. Galópolis, 99",
            phone = "(54) 8888-9999",
            whatsapp = "54990011223",
            region = Region.GALOPOLIS_E_REGIAO,
            images = emptyList()
        ),
        Establishment(
            name = "Pousada Cricuva",
            description = "Aconchego e tranquilidade.",
            address = "Av. Cricuva, 20",
            phone = "(54) 1010-2020",
            whatsapp = "54994455667",
            region = Region.CRIUVA,
            images = emptyList()
        ),
        Establishment(
            name = "Santuário Turismo",
            description = "Roteiros de turismo religioso e visitas guiadas.",
            address = "Rua Santuário, 5",
            phone = "(54) 3030-4040",
            whatsapp = "54997775544",
            region = Region.TURISMO_RELIGIOSO,
            images = emptyList()
        ),
        Establishment(
            name = "Agência ViajaMais",
            description = "Pacotes turísticos e excursões.",
            address = "R. Agencias, 77",
            phone = "(54) 7070-8080",
            whatsapp = "54993311000",
            region = Region.AGENCIA_TURISMO,
            images = emptyList()
        ),
        Establishment(
            name = "Agente Turístico Local",
            description = "Guias locais e roteiros personalizados.",
            address = "Rua dos Guias, 12",
            phone = "(54) 9090-0000",
            whatsapp = "54998877665",
            region = Region.AGENTES_TURISMO,
            images = emptyList()
        ),
        Establishment(
            name = "Transportes Rápido",
            description = "Serviço de transporte turístico e transfers.",
            address = "Terminal Rodoviário, s/n",
            phone = "(54) 1212-3434",
            whatsapp = "54995544332",
            region = Region.TRANSPORTADORES_TURISTICOS,
            images = emptyList()
        )
    )

    fun getEstablishmentsForRegion(region: Region): List<Establishment> {
        return allEstablishments.filter { it.region == region }
    }
}
