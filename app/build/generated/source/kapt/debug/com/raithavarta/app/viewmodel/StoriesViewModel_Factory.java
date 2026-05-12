package com.raithavarta.app.viewmodel;

import com.raithavarta.app.repository.StoryRepository;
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
public final class StoriesViewModel_Factory implements Factory<StoriesViewModel> {
  private final Provider<StoryRepository> repositoryProvider;

  public StoriesViewModel_Factory(Provider<StoryRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public StoriesViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static StoriesViewModel_Factory create(Provider<StoryRepository> repositoryProvider) {
    return new StoriesViewModel_Factory(repositoryProvider);
  }

  public static StoriesViewModel newInstance(StoryRepository repository) {
    return new StoriesViewModel(repository);
  }
}
