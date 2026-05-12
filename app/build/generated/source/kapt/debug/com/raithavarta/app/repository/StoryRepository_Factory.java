package com.raithavarta.app.repository;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class StoryRepository_Factory implements Factory<StoryRepository> {
  @Override
  public StoryRepository get() {
    return newInstance();
  }

  public static StoryRepository_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static StoryRepository newInstance() {
    return new StoryRepository();
  }

  private static final class InstanceHolder {
    private static final StoryRepository_Factory INSTANCE = new StoryRepository_Factory();
  }
}
