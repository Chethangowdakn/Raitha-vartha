package com.raithavarta.app.repository;

import com.raithavarta.app.database.TipDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class TipRepository_Factory implements Factory<TipRepository> {
  private final Provider<TipDao> tipDaoProvider;

  public TipRepository_Factory(Provider<TipDao> tipDaoProvider) {
    this.tipDaoProvider = tipDaoProvider;
  }

  @Override
  public TipRepository get() {
    return newInstance(tipDaoProvider.get());
  }

  public static TipRepository_Factory create(Provider<TipDao> tipDaoProvider) {
    return new TipRepository_Factory(tipDaoProvider);
  }

  public static TipRepository newInstance(TipDao tipDao) {
    return new TipRepository(tipDao);
  }
}
