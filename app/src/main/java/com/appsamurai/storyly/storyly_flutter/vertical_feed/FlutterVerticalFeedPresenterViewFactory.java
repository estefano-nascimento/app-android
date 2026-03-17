package com.appsamurai.storyly.storyly_flutter.vertical_feed;

import android.content.Context;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.StandardMessageCodec;
import io.flutter.plugin.platform.PlatformView;
import io.flutter.plugin.platform.PlatformViewFactory;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\r\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0007\u001a\u00020\u00068\u0001@\u0001X\u0080.¢\u0006\u0012\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014"}, d2 = {"Lcom/appsamurai/storyly/storyly_flutter/vertical_feed/FlutterVerticalFeedPresenterViewFactory;", "Lio/flutter/plugin/platform/PlatformViewFactory;", "Lio/flutter/plugin/common/BinaryMessenger;", "messenger", "<init>", "(Lio/flutter/plugin/common/BinaryMessenger;)V", "Landroid/content/Context;", "context", "", "viewId", "", "args", "Lio/flutter/plugin/platform/PlatformView;", "create", "(Landroid/content/Context;ILjava/lang/Object;)Lio/flutter/plugin/platform/PlatformView;", "Landroid/content/Context;", "getContext$storyly_flutter_release", "()Landroid/content/Context;", "setContext$storyly_flutter_release", "(Landroid/content/Context;)V", "Lio/flutter/plugin/common/BinaryMessenger;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FlutterVerticalFeedPresenterViewFactory extends PlatformViewFactory {
    public Context context;
    private final BinaryMessenger messenger;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlutterVerticalFeedPresenterViewFactory(BinaryMessenger binaryMessenger) {
        super(StandardMessageCodec.INSTANCE);
        Intrinsics.checkNotNullParameter(binaryMessenger, "");
        this.messenger = binaryMessenger;
    }

    public final Context getContext$storyly_flutter_release() {
        Context context = this.context;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    @Override // io.flutter.plugin.platform.PlatformViewFactory
    public final PlatformView create(Context context, int viewId, Object args) {
        Context context$storyly_flutter_release = getContext$storyly_flutter_release();
        BinaryMessenger binaryMessenger = this.messenger;
        Intrinsics.checkNotNull(args, "");
        return new FlutterVerticalFeedPresenterView(context$storyly_flutter_release, binaryMessenger, viewId, (HashMap) args);
    }

    public final void setContext$storyly_flutter_release(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.context = context;
    }
}
