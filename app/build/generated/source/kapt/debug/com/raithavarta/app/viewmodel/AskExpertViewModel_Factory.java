package com.raithavarta.app.viewmodel;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class AskExpertViewModel_Factory implements Factory<AskExpertViewModel> {
  @Override
  public AskExpertViewModel get() {
    return newInstance();
  }

  public static AskExpertViewModel_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static AskExpertViewModel newInstance() {
    return new AskExpertViewModel();
  }

  private static final class InstanceHolder {
    private static final AskExpertViewModel_Factory INSTANCE = new AskExpertViewModel_Factory();
  }
}
