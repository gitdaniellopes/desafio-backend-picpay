package di

import infra.config.client.client
import org.koin.dsl.module

object ClientHttpModule {
    val module = module {
        single {
            client
        }
    }
}