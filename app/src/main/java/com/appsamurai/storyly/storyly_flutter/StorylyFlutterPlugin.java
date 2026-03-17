package com.appsamurai.storyly.storyly_flutter;

import android.app.Activity;
import com.appsamurai.storyly.storyly_flutter.vertical_feed.FlutterVerticalFeedBarViewFactory;
import com.appsamurai.storyly.storyly_flutter.vertical_feed.FlutterVerticalFeedPresenterViewFactory;
import com.appsamurai.storyly.storyly_flutter.vertical_feed.FlutterVerticalFeedViewFactory;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.platform.PlatformViewRegistry;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0004J\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\tR\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d"}, d2 = {"Lcom/appsamurai/storyly/storyly_flutter/StorylyFlutterPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "<init>", "()V", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "binding", "", "onAttachedToActivity", "(Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;)V", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "flutterPluginBinding", "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "onDetachedFromActivity", "onDetachedFromActivityForConfigChanges", "onDetachedFromEngine", "onReattachedToActivityForConfigChanges", "Lcom/appsamurai/storyly/storyly_flutter/FlutterStorylyViewFactory;", "flutterStorylyViewFactory", "Lcom/appsamurai/storyly/storyly_flutter/FlutterStorylyViewFactory;", "Lcom/appsamurai/storyly/storyly_flutter/vertical_feed/FlutterVerticalFeedBarViewFactory;", "flutterVerticalFeedBarViewFactory", "Lcom/appsamurai/storyly/storyly_flutter/vertical_feed/FlutterVerticalFeedBarViewFactory;", "Lcom/appsamurai/storyly/storyly_flutter/vertical_feed/FlutterVerticalFeedPresenterViewFactory;", "flutterVerticalFeedPresenterViewFactory", "Lcom/appsamurai/storyly/storyly_flutter/vertical_feed/FlutterVerticalFeedPresenterViewFactory;", "Lcom/appsamurai/storyly/storyly_flutter/vertical_feed/FlutterVerticalFeedViewFactory;", "flutterVerticalFeedViewFactory", "Lcom/appsamurai/storyly/storyly_flutter/vertical_feed/FlutterVerticalFeedViewFactory;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class StorylyFlutterPlugin implements FlutterPlugin, ActivityAware {
    private FlutterStorylyViewFactory flutterStorylyViewFactory;
    private FlutterVerticalFeedBarViewFactory flutterVerticalFeedBarViewFactory;
    private FlutterVerticalFeedPresenterViewFactory flutterVerticalFeedPresenterViewFactory;
    private FlutterVerticalFeedViewFactory flutterVerticalFeedViewFactory;

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivity() {
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivityForConfigChanges() {
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.checkNotNullParameter(flutterPluginBinding, "");
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger, "");
        this.flutterStorylyViewFactory = new FlutterStorylyViewFactory(binaryMessenger);
        PlatformViewRegistry platformViewRegistry = flutterPluginBinding.getPlatformViewRegistry();
        FlutterStorylyViewFactory flutterStorylyViewFactory = this.flutterStorylyViewFactory;
        FlutterVerticalFeedPresenterViewFactory flutterVerticalFeedPresenterViewFactory = null;
        if (flutterStorylyViewFactory == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            flutterStorylyViewFactory = null;
        }
        platformViewRegistry.registerViewFactory("FlutterStorylyView", flutterStorylyViewFactory);
        BinaryMessenger binaryMessenger2 = flutterPluginBinding.getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger2, "");
        this.flutterVerticalFeedViewFactory = new FlutterVerticalFeedViewFactory(binaryMessenger2);
        PlatformViewRegistry platformViewRegistry2 = flutterPluginBinding.getPlatformViewRegistry();
        FlutterVerticalFeedViewFactory flutterVerticalFeedViewFactory = this.flutterVerticalFeedViewFactory;
        if (flutterVerticalFeedViewFactory == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            flutterVerticalFeedViewFactory = null;
        }
        platformViewRegistry2.registerViewFactory("FlutterVerticalFeed", flutterVerticalFeedViewFactory);
        BinaryMessenger binaryMessenger3 = flutterPluginBinding.getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger3, "");
        this.flutterVerticalFeedBarViewFactory = new FlutterVerticalFeedBarViewFactory(binaryMessenger3);
        PlatformViewRegistry platformViewRegistry3 = flutterPluginBinding.getPlatformViewRegistry();
        FlutterVerticalFeedBarViewFactory flutterVerticalFeedBarViewFactory = this.flutterVerticalFeedBarViewFactory;
        if (flutterVerticalFeedBarViewFactory == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            flutterVerticalFeedBarViewFactory = null;
        }
        platformViewRegistry3.registerViewFactory("FlutterVerticalFeedBar", flutterVerticalFeedBarViewFactory);
        BinaryMessenger binaryMessenger4 = flutterPluginBinding.getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger4, "");
        this.flutterVerticalFeedPresenterViewFactory = new FlutterVerticalFeedPresenterViewFactory(binaryMessenger4);
        PlatformViewRegistry platformViewRegistry4 = flutterPluginBinding.getPlatformViewRegistry();
        FlutterVerticalFeedPresenterViewFactory flutterVerticalFeedPresenterViewFactory2 = this.flutterVerticalFeedPresenterViewFactory;
        if (flutterVerticalFeedPresenterViewFactory2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            flutterVerticalFeedPresenterViewFactory = flutterVerticalFeedPresenterViewFactory2;
        }
        platformViewRegistry4.registerViewFactory("FlutterVerticalFeedPresenter", flutterVerticalFeedPresenterViewFactory);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onAttachedToActivity(ActivityPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "");
        FlutterStorylyViewFactory flutterStorylyViewFactory = this.flutterStorylyViewFactory;
        FlutterVerticalFeedPresenterViewFactory flutterVerticalFeedPresenterViewFactory = null;
        if (flutterStorylyViewFactory == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            flutterStorylyViewFactory = null;
        }
        Activity activity = binding.getActivity();
        Intrinsics.checkNotNullExpressionValue(activity, "");
        flutterStorylyViewFactory.setContext$storyly_flutter_release(activity);
        FlutterVerticalFeedViewFactory flutterVerticalFeedViewFactory = this.flutterVerticalFeedViewFactory;
        if (flutterVerticalFeedViewFactory == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            flutterVerticalFeedViewFactory = null;
        }
        Activity activity2 = binding.getActivity();
        Intrinsics.checkNotNullExpressionValue(activity2, "");
        flutterVerticalFeedViewFactory.setContext$storyly_flutter_release(activity2);
        FlutterVerticalFeedBarViewFactory flutterVerticalFeedBarViewFactory = this.flutterVerticalFeedBarViewFactory;
        if (flutterVerticalFeedBarViewFactory == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            flutterVerticalFeedBarViewFactory = null;
        }
        Activity activity3 = binding.getActivity();
        Intrinsics.checkNotNullExpressionValue(activity3, "");
        flutterVerticalFeedBarViewFactory.setContext$storyly_flutter_release(activity3);
        FlutterVerticalFeedPresenterViewFactory flutterVerticalFeedPresenterViewFactory2 = this.flutterVerticalFeedPresenterViewFactory;
        if (flutterVerticalFeedPresenterViewFactory2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            flutterVerticalFeedPresenterViewFactory = flutterVerticalFeedPresenterViewFactory2;
        }
        Activity activity4 = binding.getActivity();
        Intrinsics.checkNotNullExpressionValue(activity4, "");
        flutterVerticalFeedPresenterViewFactory.setContext$storyly_flutter_release(activity4);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "");
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "");
    }
}
