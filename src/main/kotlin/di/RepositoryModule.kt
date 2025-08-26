package di

import domain.repository.TransactionRepository
import domain.repository.UserRepository
import infra.repository.TransactionRepositoryImpl
import infra.repository.UserRepositoryImpl
import org.koin.dsl.module

object RepositoryModule {
    val module = module {
        single<UserRepository> { UserRepositoryImpl(get()) }
        single<TransactionRepository> { TransactionRepositoryImpl(get()) }
    }
}