package com.raithavarta.app.di;

import com.raithavarta.app.database.RaithaDatabase;
import com.raithavarta.app.database.TipDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class AppModule_ProvideTipDaoFactory implements Factory<TipDao> {
  private final Provider<RaithaDatabase> databaseProvider;

  public AppModule_ProvideTipDaoFactory(Provider<RaithaDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public TipDao get() {
    return provideTipDao(databaseProvider.get());
  }

  public static AppModule_ProvideTipDaoFactory create(Provider<RaithaDatabase> databaseProvider) {
    return new AppModule_ProvideTipDaoFactory(databaseProvider);
  }

  public static TipDao provideTipDao(RaithaDatabase database) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideTipDao(database));
  }
}
