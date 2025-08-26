package di

import domain.services.AuthorizationTransactionService
import domain.services.NotificationService
import domain.services.TransactionService
import domain.services.UserService
import org.koin.dsl.module

object ServiceModule {
    val module = module {
        single<UserService> { UserService(get()) }
        single<TransactionService> { TransactionService(get(), get(), get(), get()) }
        single<NotificationService> { NotificationService(get()) }
        single<AuthorizationTransactionService> { AuthorizationTransactionService(get()) }
    }
}