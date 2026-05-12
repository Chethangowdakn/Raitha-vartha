package com.raithavarta.app.viewmodel;

import com.raithavarta.app.repository.TipRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class TipsViewModel_Factory implements Factory<TipsViewModel> {
  private final Provider<TipRepository> repositoryProvider;

  public TipsViewModel_Factory(Provider<TipRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public TipsViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static TipsViewModel_Factory create(Provider<TipRepository> repositoryProvider) {
    return new TipsViewModel_Factory(repositoryProvider);
  }

  public static TipsViewModel newInstance(TipRepository repository) {
    return new TipsViewModel(repository);
  }
}
