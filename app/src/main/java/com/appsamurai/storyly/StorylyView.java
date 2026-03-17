package com.appsamurai.storyly;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.net.UrlQuerySanitizer;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.provider.FontRequest;
import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.text.FontRequestEmojiCompatConfig;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.appsamurai.storyly.PlayMode;
import com.appsamurai.storyly.StorylyView;
import com.appsamurai.storyly.ad.StorylyAdViewProvider;
import com.appsamurai.storyly.analytics.StorylyEvent;
import com.appsamurai.storyly.data.c1;
import com.appsamurai.storyly.data.f0;
import com.appsamurai.storyly.data.i0;
import com.appsamurai.storyly.data.m0;
import com.appsamurai.storyly.data.managers.product.STRCart;
import com.appsamurai.storyly.data.managers.product.STRCartItem;
import com.appsamurai.storyly.data.managers.product.STRProductInformation;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.data.o0;
import com.appsamurai.storyly.data.p0;
import com.appsamurai.storyly.data.q0;
import com.appsamurai.storyly.log.StorylyLogListener;
import com.appsamurai.storyly.storylylist.StorylyListRecyclerView;
import com.appsamurai.storyly.storylylist.c0;
import com.appsamurai.storyly.storylylist.g0;
import com.appsamurai.storyly.storylypresenter.StorylyDialogFragment;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002<DB%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0014\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0015\u0010\u0013J\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u001d\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b\u001d\u0010!J\u0015\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\f¢\u0006\u0004\b&\u0010\u0017J\u0015\u0010)\u001a\u00020\f2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\f¢\u0006\u0004\b+\u0010\u0017J\r\u0010,\u001a\u00020\f¢\u0006\u0004\b,\u0010\u0017J\u001b\u00100\u001a\u00020\f2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-¢\u0006\u0004\b0\u00101J\u001b\u00102\u001a\u00020\f2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-¢\u0006\u0004\b2\u00101J\u0015\u00105\u001a\u00020\f2\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u0015\u00108\u001a\u00020\f2\u0006\u00107\u001a\u00020\u0018¢\u0006\u0004\b8\u00109R+\u0010B\u001a\u00020:2\u0006\u0010;\u001a\u00020:8G@GX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR$\u0010J\u001a\u0004\u0018\u00010C8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR$\u0010R\u001a\u0004\u0018\u00010K8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR.\u0010[\u001a\u0004\u0018\u00010S2\b\u0010T\u001a\u0004\u0018\u00010S8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR$\u0010c\u001a\u0004\u0018\u00010\\8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\u001b\u0010i\u001a\u00020d8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010hR\u001b\u0010n\u001a\u00020j8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\bk\u0010f\u001a\u0004\bl\u0010mR\u001b\u0010s\u001a\u00020o8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\bp\u0010f\u001a\u0004\bq\u0010rR\u001b\u0010x\u001a\u00020t8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\bu\u0010f\u001a\u0004\bv\u0010wR\u001b\u0010}\u001a\u00020y8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\bz\u0010f\u001a\u0004\b{\u0010|R\u001e\u0010\u0082\u0001\u001a\u00020~8CX\u0083\u0084\u0002¢\u0006\u000e\n\u0004\b\u007f\u0010f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R \u0010\u0087\u0001\u001a\u00030\u0083\u00018CX\u0083\u0084\u0002¢\u0006\u000f\n\u0005\b\u0084\u0001\u0010f\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R \u0010\u008c\u0001\u001a\u00030\u0088\u00018CX\u0083\u0084\u0002¢\u0006\u000f\n\u0005\b\u0089\u0001\u0010f\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R7\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u008d\u00012\t\u0010;\u001a\u0005\u0018\u00010\u008d\u00018C@CX\u0083\u008e\u0002¢\u0006\u0017\n\u0005\b\u008e\u0001\u0010=\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R3\u0010\u009c\u0001\u001a\f\u0012\u0005\u0012\u00030\u0095\u0001\u0018\u00010\u0094\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u0006\b\u009a\u0001\u0010\u009b\u0001R \u0010¡\u0001\u001a\u00030\u009d\u00018CX\u0083\u0084\u0002¢\u0006\u000f\n\u0005\b\u009e\u0001\u0010f\u001a\u0006\b\u009f\u0001\u0010 \u0001R\u001a\u0010£\u0001\u001a\u0005\u0018\u00010\u008d\u00018CX\u0082\u0004¢\u0006\b\u001a\u0006\b¢\u0001\u0010\u0090\u0001"}, d2 = {"Lcom/appsamurai/storyly/StorylyView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "restoreData", "", "setupView", "(Z)V", "hasWindowFocus", "onWindowFocusChanged", "animationResId", "resumeStory", "(Ljava/lang/Integer;)V", "pauseStory", "closeStory", "refresh", "()V", "", "storyGroupId", "storyId", "Lcom/appsamurai/storyly/PlayMode;", "play", "openStory", "(Ljava/lang/String;Ljava/lang/String;Lcom/appsamurai/storyly/PlayMode;)Z", "Landroid/net/Uri;", "payload", "(Landroid/net/Uri;)Z", "Landroid/view/View;", "externalActionView", "showExternalActionView", "(Landroid/view/View;)V", "dismissExternalActionView", "Landroidx/fragment/app/Fragment;", "externalFragment", "showExternalFragment", "(Landroidx/fragment/app/Fragment;)V", "dismissExternalFragment", "dismissAllExternalFragment", "", "Lcom/appsamurai/storyly/data/managers/product/STRProductItem;", "products", "hydrateProducts", "(Ljava/util/List;)V", "hydrateWishlist", "Lcom/appsamurai/storyly/data/managers/product/STRCart;", "cart", "updateCart", "(Lcom/appsamurai/storyly/data/managers/product/STRCart;)V", "contentDescription", "setStorylyContentDescription", "(Ljava/lang/String;)V", "Lcom/appsamurai/storyly/StorylyInit;", "<set-?>", "a", "Lkotlin/properties/ReadWriteProperty;", "getStorylyInit", "()Lcom/appsamurai/storyly/StorylyInit;", "setStorylyInit", "(Lcom/appsamurai/storyly/StorylyInit;)V", "storylyInit", "Lcom/appsamurai/storyly/StorylyListener;", "b", "Lcom/appsamurai/storyly/StorylyListener;", "getStorylyListener", "()Lcom/appsamurai/storyly/StorylyListener;", "setStorylyListener", "(Lcom/appsamurai/storyly/StorylyListener;)V", "storylyListener", "Lcom/appsamurai/storyly/StorylyProductListener;", com.appsamurai.storyly.util.ui.blur.c.c, "Lcom/appsamurai/storyly/StorylyProductListener;", "getStorylyProductListener", "()Lcom/appsamurai/storyly/StorylyProductListener;", "setStorylyProductListener", "(Lcom/appsamurai/storyly/StorylyProductListener;)V", "storylyProductListener", "Lcom/appsamurai/storyly/log/StorylyLogListener;", "value", "d", "Lcom/appsamurai/storyly/log/StorylyLogListener;", "getStorylyLogListener", "()Lcom/appsamurai/storyly/log/StorylyLogListener;", "setStorylyLogListener", "(Lcom/appsamurai/storyly/log/StorylyLogListener;)V", "storylyLogListener", "Lcom/appsamurai/storyly/ad/StorylyAdViewProvider;", "e", "Lcom/appsamurai/storyly/ad/StorylyAdViewProvider;", "getStorylyAdViewProvider", "()Lcom/appsamurai/storyly/ad/StorylyAdViewProvider;", "setStorylyAdViewProvider", "(Lcom/appsamurai/storyly/ad/StorylyAdViewProvider;)V", "storylyAdViewProvider", "Lcom/appsamurai/storyly/data/managers/storage/d;", "f", "Lkotlin/Lazy;", "getSeenStateSharedPreferencesManager", "()Lcom/appsamurai/storyly/data/managers/storage/d;", "seenStateSharedPreferencesManager", "Lcom/appsamurai/storyly/data/managers/storage/c;", "g", "getOnScreenEventSharedPreferences", "()Lcom/appsamurai/storyly/data/managers/storage/c;", "onScreenEventSharedPreferences", "Lcom/appsamurai/storyly/data/managers/storage/b;", "h", "getLoadCompletedEventSharedPreferences", "()Lcom/appsamurai/storyly/data/managers/storage/b;", "loadCompletedEventSharedPreferences", "Lcom/appsamurai/storyly/analytics/c;", "i", "getVisibilityChecker", "()Lcom/appsamurai/storyly/analytics/c;", "visibilityChecker", "Lcom/appsamurai/storyly/data/managers/ad/c;", "j", "getAdViewManager", "()Lcom/appsamurai/storyly/data/managers/ad/c;", "adViewManager", "Lcom/appsamurai/storyly/data/managers/processing/g;", "k", "getStorylyDataManager", "()Lcom/appsamurai/storyly/data/managers/processing/g;", "storylyDataManager", "Lcom/appsamurai/storyly/analytics/f;", "l", "getStorylyTracker", "()Lcom/appsamurai/storyly/analytics/f;", "storylyTracker", "Lcom/appsamurai/storyly/localization/a;", "m", "getLocalizationManager", "()Lcom/appsamurai/storyly/localization/a;", "localizationManager", "Lcom/appsamurai/storyly/storylylist/StorylyListRecyclerView;", "q", "get_storylyListRecyclerView", "()Lcom/appsamurai/storyly/storylylist/StorylyListRecyclerView;", "set_storylyListRecyclerView", "(Lcom/appsamurai/storyly/storylylist/StorylyListRecyclerView;)V", "_storylyListRecyclerView", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "r", "Ljava/lang/ref/WeakReference;", "getActivity", "()Ljava/lang/ref/WeakReference;", "setActivity", "(Ljava/lang/ref/WeakReference;)V", "activity", "Lcom/appsamurai/storyly/storylylist/c0;", "y", "getSizeResolver", "()Lcom/appsamurai/storyly/storylylist/c0;", "sizeResolver", "getStorylyListRecyclerView", "storylyListRecyclerView"}, k = 1, mv = {1, 5, 1})
public final class StorylyView extends FrameLayout {
    public static final /* synthetic */ KProperty<Object>[] z = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(StorylyView.class, "storylyInit", "getStorylyInit()Lcom/appsamurai/storyly/StorylyInit;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(StorylyView.class, "_storylyListRecyclerView", "get_storylyListRecyclerView()Lcom/appsamurai/storyly/storylylist/StorylyListRecyclerView;", 0))};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ReadWriteProperty storylyInit;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public StorylyListener storylyListener;

    /* JADX INFO: renamed from: c */
    public StorylyProductListener storylyProductListener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public StorylyLogListener storylyLogListener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public StorylyAdViewProvider storylyAdViewProvider;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Lazy seenStateSharedPreferencesManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Lazy onScreenEventSharedPreferences;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Lazy loadCompletedEventSharedPreferences;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Lazy visibilityChecker;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy adViewManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy storylyDataManager;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Lazy storylyTracker;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy localizationManager;
    public com.appsamurai.storyly.storylylist.j n;

    /* JADX INFO: renamed from: o */
    public Uri f31o;
    public a p;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final ReadWriteProperty _storylyListRecyclerView;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public WeakReference<Activity> activity;
    public com.appsamurai.storyly.storylypresenter.b s;
    public StorylyDialogFragment t;
    public boolean u;
    public boolean v;
    public Integer w;

    /* JADX INFO: renamed from: x */
    public Integer f32x;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final Lazy sizeResolver;

    public static final class k extends EmojiCompat.InitCallback {
        @Override // androidx.emoji2.text.EmojiCompat.InitCallback
        public final void onFailed(Throwable th) {
            com.appsamurai.storyly.log.a.a.b(Intrinsics.stringPlus("EmojiCompat initialization failed:", th == null ? null : th.getLocalizedMessage()));
        }

        @Override // androidx.emoji2.text.EmojiCompat.InitCallback
        public final void onInitialized() {
            com.appsamurai.storyly.log.a.a.a("EmojiCompat initialized");
        }
    }

    public static final class o extends ObservableProperty<StorylyInit> {
        public final /* synthetic */ StorylyView a;
        public final /* synthetic */ Context b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(Object obj, StorylyView storylyView, Context context) {
            super(obj);
            this.a = storylyView;
            this.b = context;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, StorylyInit storylyInit, StorylyInit storylyInit2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            com.appsamurai.storyly.log.a aVar = com.appsamurai.storyly.log.a.a;
            StringBuilder sb = new StringBuilder("StorylyInit: ");
            sb.append(this.a.getStorylyInit().getStorylyId());
            sb.append(", labels: ");
            sb.append(this.a.getStorylyInit().getConfig().getLabels());
            sb.append(", user data: ");
            sb.append(this.a.getStorylyInit().getConfig().getUserData().keySet());
            sb.append(", custom parameter: ");
            sb.append((Object) this.a.getStorylyInit().getConfig().getCustomParameter());
            aVar.a(sb.toString());
            if (StringsKt.isBlank(this.a.getStorylyInit().getStorylyId())) {
                return;
            }
            this.a.getStorylyInit().getConfig().getProduct().setPriceFormatter$storyly_release(new com.appsamurai.storyly.util.formatter.e(this.b));
            this.a.getStorylyTracker().a(this.a.getStorylyInit());
            this.a.getStorylyDataManager().a(this.a.getStorylyInit());
            this.a.getLocalizationManager().a(this.a.getStorylyInit().getConfig().getLanguage());
            this.a.getStorylyInit().getConfig().setOnDataUpdate$storyly_release(this.a.new r());
            StorylyView.a(this.a, com.appsamurai.storyly.data.managers.processing.f.StorylyLocalData, (Function0) null, (Function0) null, 6);
            StorylyView.a(this.a, com.appsamurai.storyly.data.managers.processing.f.StorylyData, (Function0) null, (Function0) null, 6);
            this.a.a(false);
        }
    }

    public static final class p extends ObservableProperty<StorylyListRecyclerView> {
        public final /* synthetic */ StorylyView a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(Object obj, StorylyView storylyView) {
            super(null);
            this.a = storylyView;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, StorylyListRecyclerView storylyListRecyclerView, StorylyListRecyclerView storylyListRecyclerView2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            this.a.getVisibilityChecker().d = this.a.get_storylyListRecyclerView();
        }
    }

    public /* synthetic */ StorylyView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    public static final void access$onStoryEvent(StorylyView storylyView, StorylyEvent storylyEvent, StoryGroup storyGroup, Story story, StoryComponent storyComponent) {
        StorylyListener storylyListener = storylyView.storylyListener;
        if (storylyListener != null) {
            storylyListener.storylyEvent(storylyView, storylyEvent, storyGroup, story, storyComponent);
        }
    }

    public static /* synthetic */ void closeStory$default(StorylyView storylyView, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = null;
        }
        storylyView.closeStory(num);
    }

    public final com.appsamurai.storyly.data.managers.ad.c getAdViewManager() {
        return (com.appsamurai.storyly.data.managers.ad.c) this.adViewManager.getValue();
    }

    private final com.appsamurai.storyly.data.managers.storage.b getLoadCompletedEventSharedPreferences() {
        return (com.appsamurai.storyly.data.managers.storage.b) this.loadCompletedEventSharedPreferences.getValue();
    }

    public final com.appsamurai.storyly.localization.a getLocalizationManager() {
        return (com.appsamurai.storyly.localization.a) this.localizationManager.getValue();
    }

    private final com.appsamurai.storyly.data.managers.storage.c getOnScreenEventSharedPreferences() {
        return (com.appsamurai.storyly.data.managers.storage.c) this.onScreenEventSharedPreferences.getValue();
    }

    private final com.appsamurai.storyly.data.managers.storage.d getSeenStateSharedPreferencesManager() {
        return (com.appsamurai.storyly.data.managers.storage.d) this.seenStateSharedPreferencesManager.getValue();
    }

    private final c0 getSizeResolver() {
        return (c0) this.sizeResolver.getValue();
    }

    public final com.appsamurai.storyly.data.managers.processing.g getStorylyDataManager() {
        return (com.appsamurai.storyly.data.managers.processing.g) this.storylyDataManager.getValue();
    }

    public final com.appsamurai.storyly.analytics.f getStorylyTracker() {
        return (com.appsamurai.storyly.analytics.f) this.storylyTracker.getValue();
    }

    public final com.appsamurai.storyly.analytics.c getVisibilityChecker() {
        return (com.appsamurai.storyly.analytics.c) this.visibilityChecker.getValue();
    }

    public final StorylyListRecyclerView get_storylyListRecyclerView() {
        return (StorylyListRecyclerView) this._storylyListRecyclerView.getValue(this, z[1]);
    }

    public static /* synthetic */ boolean openStory$default(StorylyView storylyView, String str, String str2, PlayMode playMode, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        if ((i2 & 4) != 0) {
            playMode = PlayMode.Default;
        }
        return storylyView.openStory(str, str2, playMode);
    }

    public static /* synthetic */ void pauseStory$default(StorylyView storylyView, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = null;
        }
        storylyView.pauseStory(num);
    }

    public static /* synthetic */ void resumeStory$default(StorylyView storylyView, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = null;
        }
        storylyView.resumeStory(num);
    }

    private final void set_storylyListRecyclerView(StorylyListRecyclerView storylyListRecyclerView) {
        this._storylyListRecyclerView.setValue(this, z[1], storylyListRecyclerView);
    }

    public final void setupView(boolean restoreData) {
        List<i0> list;
        com.appsamurai.storyly.storylylist.j jVar;
        com.appsamurai.storyly.storylylist.n nVar;
        StorylyListRecyclerView storylyListRecyclerView = getStorylyListRecyclerView();
        Unit unit = null;
        unit = null;
        if (storylyListRecyclerView == null) {
            list = null;
        } else {
            List<i0> storylyGroupItems$storyly_release = storylyListRecyclerView.getStorylyGroupItems$storyly_release();
            ArrayList arrayList = new ArrayList();
            for (i0 i0Var : storylyGroupItems$storyly_release) {
                i0 i0VarA = i0Var == null ? null : i0Var.a();
                if (i0VarA != null) {
                    arrayList.add(i0VarA);
                }
            }
            removeView(storylyListRecyclerView);
            list = arrayList;
        }
        set_storylyListRecyclerView(null);
        StorylyListRecyclerView storylyListRecyclerView2 = getStorylyListRecyclerView();
        if (storylyListRecyclerView2 == null || (jVar = this.n) == null) {
            return;
        }
        setBackgroundColor(jVar.c.e);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        g0 g0Var = jVar.a;
        if (g0Var != null && (nVar = g0Var.a) != null) {
            ViewGroup.LayoutParams layoutParams2 = storylyListRecyclerView2.getLayoutParams();
            FrameLayout.LayoutParams layoutParams3 = layoutParams2 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams2 : null;
            if (layoutParams3 != null) {
                com.appsamurai.storyly.storylylist.a aVar = jVar.c;
                if (aVar.a == StoryGroupListOrientation.Horizontal) {
                    layoutParams3.topMargin = aVar.f;
                    layoutParams3.bottomMargin = aVar.g;
                } else {
                    layoutParams3.setMarginStart(aVar.h);
                    layoutParams3.setMarginEnd(jVar.c.i);
                }
            }
            if (getSizeResolver().e && layoutParams != null) {
                layoutParams.height = (int) nVar.b;
            }
            if (getSizeResolver().d && layoutParams != null) {
                layoutParams.width = (int) nVar.a;
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            if (jVar.c.a == StoryGroupListOrientation.Horizontal && getSizeResolver().e && layoutParams != null) {
                layoutParams.height = -2;
            }
            if (jVar.c.a == StoryGroupListOrientation.Vertical && getSizeResolver().d && layoutParams != null) {
                layoutParams.width = -2;
            }
        }
        if (layoutParams != null) {
            setLayoutParams(layoutParams);
        }
        addView(storylyListRecyclerView2);
        CharSequence contentDescription = getContentDescription();
        if (contentDescription == null) {
            contentDescription = getResources().getString(R.string.st_desc_story_bar_default);
        }
        storylyListRecyclerView2.setContentDescription(contentDescription);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        this.activity = new WeakReference<>(com.appsamurai.storyly.util.h.a(context));
        List<i0> listEmptyList = list;
        if (restoreData) {
            if (list == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            storylyListRecyclerView2.setStorylyAdapterData$storyly_release(listEmptyList);
        }
    }

    public final void a(final f0 f0Var, final com.appsamurai.storyly.data.managers.processing.f fVar) {
        final List<i0> listEmptyList = f0Var == null ? null : f0Var.a;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        if (listEmptyList.isEmpty()) {
            if (fVar != com.appsamurai.storyly.data.managers.processing.f.StorylyLocalData) {
                IntRange intRangeUntil = RangesKt.until(0, 4);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
                Iterator<Integer> it = intRangeUntil.iterator();
                while (it.hasNext()) {
                    ((IntIterator) it).nextInt();
                    arrayList.add(null);
                }
                listEmptyList = arrayList;
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.appsamurai.storyly.StorylyView$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                StorylyView.a(this.f$0, f0Var, listEmptyList, fVar);
            }
        });
    }

    public final void b() {
        Integer num = this.w;
        if (num != null) {
            int iIntValue = num.intValue();
            WeakReference<Activity> activity = getActivity();
            Activity activity2 = activity == null ? null : activity.get();
            if (activity2 != null) {
                activity2.setRequestedOrientation(iIntValue);
            }
        }
        this.w = null;
    }

    public final void c() {
        try {
            EmojiCompat.IsEnabledMessageCompanion().ColorUtils();
        } catch (IllegalStateException unused) {
            EmojiCompat.ColorUtils(new FontRequestEmojiCompatConfig(getContext(), new FontRequest("com.google.android.gms.fonts", "com.google.android.gms", "Noto Color Emoji Compat", R.array.com_google_android_gms_fonts_certs)).ColorUtilsCompanion(true).IsEnabledMessage(new k()));
        }
    }

    public final void closeStory(Integer animationResId) {
        com.appsamurai.storyly.storylypresenter.b bVar = this.s;
        if (bVar != null) {
            bVar.a(false, animationResId);
        }
    }

    public final void dismissAllExternalFragment() {
        StorylyDialogFragment storylyDialogFragment;
        WeakReference<Activity> weakReference = this.activity;
        if (!((weakReference == null ? null : weakReference.get()) instanceof FragmentActivity) || (storylyDialogFragment = this.t) == null) {
            return;
        }
        storylyDialogFragment.dismissAllFragments();
    }

    public final void dismissExternalFragment() {
        StorylyDialogFragment storylyDialogFragment;
        WeakReference<Activity> weakReference = this.activity;
        if (!((weakReference == null ? null : weakReference.get()) instanceof FragmentActivity) || (storylyDialogFragment = this.t) == null) {
            return;
        }
        storylyDialogFragment.dismissLatestFragment();
    }

    public final StorylyInit getStorylyInit() {
        return (StorylyInit) this.storylyInit.getValue(this, z[0]);
    }

    public final void hydrateProducts(List<STRProductItem> products) {
        Intrinsics.checkNotNullParameter(products, "");
        a(this, com.appsamurai.storyly.data.managers.processing.f.ProductDataUpdate, new e(products, this), (Function0) null, 4);
    }

    public final void hydrateWishlist(List<STRProductItem> products) {
        Intrinsics.checkNotNullParameter(products, "");
        getStorylyDataManager().a(products);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getVisibilityChecker().d();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        StorylyListRecyclerView storylyListRecyclerView = get_storylyListRecyclerView();
        if (storylyListRecyclerView != null) {
            storylyListRecyclerView.b();
        }
        StorylyListRecyclerView storylyListRecyclerView2 = get_storylyListRecyclerView();
        if (storylyListRecyclerView2 != null) {
            storylyListRecyclerView2.c();
        }
        super.onDetachedFromWindow();
        getVisibilityChecker().e();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        boolean z2 = parcelable instanceof b;
        com.appsamurai.storyly.log.a.a.a(Intrinsics.stringPlus("StorylyView restoring instance state, is state SavedState: ", Boolean.valueOf(z2)));
        if (!z2) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        b bVar = (b) parcelable;
        super.onRestoreInstanceState(bVar.getSuperState());
        int i2 = bVar.a;
        this.w = i2 == Integer.MIN_VALUE ? null : Integer.valueOf(i2);
        String str = bVar.b;
        if (str == null || this.v || Intrinsics.areEqual(str, "")) {
            return;
        }
        a(str, (String) null, PlayMode.Default, false);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        String str;
        List<i0> storylyGroupItems$storyly_release;
        i0 i0Var;
        com.appsamurai.storyly.log.a.a.a("StorylyView saving instance state");
        b bVar = new b(super.onSaveInstanceState());
        Integer num = this.f32x;
        if (num != null) {
            int iIntValue = num.intValue();
            StorylyListRecyclerView storylyListRecyclerView = getStorylyListRecyclerView();
            if (storylyListRecyclerView == null || (storylyGroupItems$storyly_release = storylyListRecyclerView.getStorylyGroupItems$storyly_release()) == null || (i0Var = (i0) com.appsamurai.storyly.util.f.a(storylyGroupItems$storyly_release, Integer.valueOf(iIntValue))) == null || (str = i0Var.a) == null) {
                str = "";
            }
            bVar.b = str;
        }
        Integer num2 = this.w;
        bVar.a = num2 == null ? Integer.MIN_VALUE : num2.intValue();
        return bVar;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        a(true);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean hasWindowFocus) {
        super.onWindowFocusChanged(hasWindowFocus);
        if (!this.u) {
            getVisibilityChecker().a(hasWindowFocus);
            com.appsamurai.storyly.data.managers.processing.g.a(getStorylyDataManager(), com.appsamurai.storyly.data.managers.processing.f.SeenStateUpdate, null, null, 6);
        }
        if (hasWindowFocus) {
            StorylyListRecyclerView storylyListRecyclerView = get_storylyListRecyclerView();
            if (storylyListRecyclerView != null) {
                storylyListRecyclerView.d();
                return;
            }
            return;
        }
        StorylyListRecyclerView storylyListRecyclerView2 = get_storylyListRecyclerView();
        if (storylyListRecyclerView2 != null) {
            storylyListRecyclerView2.a();
        }
    }

    public final boolean openStory(final String storyGroupId, final String storyId, final PlayMode play) {
        Intrinsics.checkNotNullParameter(storyGroupId, "");
        Intrinsics.checkNotNullParameter(play, "");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.appsamurai.storyly.StorylyView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                StorylyView.a(this.f$0, storyGroupId, storyId, play);
            }
        });
        return true;
    }

    public final void refresh() {
        a(this, com.appsamurai.storyly.data.managers.processing.f.StorylyData, (Function0) null, (Function0) null, 6);
    }

    public final void setStorylyContentDescription(String contentDescription) {
        Intrinsics.checkNotNullParameter(contentDescription, "");
        StorylyListRecyclerView storylyListRecyclerView = getStorylyListRecyclerView();
        if (storylyListRecyclerView != null) {
            storylyListRecyclerView.setContentDescription(contentDescription);
        }
    }

    public final void setStorylyInit(StorylyInit storylyInit) {
        Intrinsics.checkNotNullParameter(storylyInit, "");
        this.storylyInit.setValue(this, z[0], storylyInit);
    }

    public final void setStorylyLogListener(StorylyLogListener storylyLogListener) {
        com.appsamurai.storyly.log.a aVar = com.appsamurai.storyly.log.a.a;
        com.appsamurai.storyly.log.a.d = storylyLogListener;
        this.storylyLogListener = storylyLogListener;
    }

    public final void showExternalFragment(Fragment externalFragment) {
        StorylyDialogFragment storylyDialogFragment;
        com.appsamurai.storyly.databinding.u uVar;
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(externalFragment, "");
        WeakReference<Activity> weakReference = this.activity;
        Integer numValueOf = null;
        if (!((weakReference == null ? null : weakReference.get()) instanceof FragmentActivity) || (storylyDialogFragment = this.t) == null) {
            return;
        }
        com.appsamurai.storyly.storylypresenter.b bVar = this.s;
        if (bVar != null && (uVar = bVar.e) != null && (frameLayout = uVar.b) != null) {
            numValueOf = Integer.valueOf(frameLayout.getId());
        }
        storylyDialogFragment.showExternalFragment(externalFragment, numValueOf);
    }

    public final void updateCart(STRCart cart) {
        Intrinsics.checkNotNullParameter(cart, "");
        getStorylyDataManager().a(cart);
    }

    public static final class g extends Lambda implements Function0<Unit> {
        public final void a() {
            final List<STRProductInformation> listJ = StorylyView.this.getStorylyDataManager().j();
            Handler handler = new Handler(Looper.getMainLooper());
            final StorylyView storylyView = StorylyView.this;
            handler.post(new Runnable() { // from class: com.appsamurai.storyly.StorylyView$g$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    StorylyView.g.a(storylyView, listJ);
                }
            });
        }

        @Override // kotlin.jvm.functions.Function0
        public final /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }

        public static final void a(StorylyView storylyView, List list) {
            Intrinsics.checkNotNullParameter(storylyView, "");
            Intrinsics.checkNotNullParameter(list, "");
            StorylyProductListener storylyProductListener = storylyView.getStorylyProductListener();
            if (storylyProductListener != null) {
                storylyProductListener.storylyHydration(storylyView, list);
            }
        }

        public g() {
            super(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StorylyView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "");
        Delegates delegates = Delegates.INSTANCE;
        this.storylyInit = new o(new StorylyInit("", null, 2, null), this, context);
        this.seenStateSharedPreferencesManager = LazyKt.lazy(new j(context));
        this.onScreenEventSharedPreferences = LazyKt.lazy(new i(context));
        this.loadCompletedEventSharedPreferences = LazyKt.lazy(new f(context));
        this.visibilityChecker = LazyKt.lazy(new w(context));
        this.adViewManager = LazyKt.lazy(new d());
        this.storylyDataManager = LazyKt.lazy(new q(context, this));
        this.storylyTracker = LazyKt.lazy(new v(context, this));
        this.localizationManager = LazyKt.lazy(new h(context));
        Delegates delegates2 = Delegates.INSTANCE;
        this._storylyListRecyclerView = new p(null, this);
        this.sizeResolver = LazyKt.lazy(new n());
        com.appsamurai.storyly.util.o.a(context);
        setMotionEventSplittingEnabled(false);
        this.activity = new WeakReference<>(com.appsamurai.storyly.util.h.a(context));
        c();
    }

    public static final void access$handleStoryGroupClick(StorylyView storylyView, i0 i0Var, int i2) {
        Activity activity;
        if (c.$EnumSwitchMapping$0[i0Var.g.ordinal()] == 1) {
            storylyView.a(i0Var);
            return;
        }
        Integer numValueOf = storylyView.w;
        if (numValueOf == null) {
            WeakReference<Activity> weakReference = storylyView.activity;
            numValueOf = (weakReference == null || (activity = weakReference.get()) == null) ? null : Integer.valueOf(activity.getRequestedOrientation());
        }
        storylyView.w = numValueOf;
        if (storylyView.getContext().getResources().getConfiguration().orientation != 1) {
            storylyView.f32x = Integer.valueOf(i2);
        }
        WeakReference<Activity> weakReference2 = storylyView.activity;
        Activity activity2 = weakReference2 == null ? null : weakReference2.get();
        if (activity2 != null) {
            activity2.setRequestedOrientation(1);
        }
        if (storylyView.getContext().getResources().getConfiguration().orientation != 1 || storylyView.u) {
            return;
        }
        storylyView.f32x = null;
        a(storylyView, i2, null, null, null, false, 30);
    }

    public static final void access$onStoryProductEvent(StorylyView storylyView, StorylyEvent storylyEvent, Function1 function1, Function1 function12, STRCart sTRCart, STRCartItem sTRCartItem) {
        int i2 = c.$EnumSwitchMapping$1[storylyEvent.ordinal()];
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            StorylyProductListener storylyProductListener = storylyView.storylyProductListener;
            if (storylyProductListener != null) {
                storylyProductListener.storylyEvent(storylyView, storylyEvent);
                return;
            }
            return;
        }
        com.appsamurai.storyly.d dVar = new com.appsamurai.storyly.d(storylyView, function1);
        StorylyProductListener storylyProductListener2 = storylyView.storylyProductListener;
        if (storylyProductListener2 != null) {
            storylyProductListener2.storylyUpdateCartEvent(storylyView, storylyEvent, sTRCart, sTRCartItem, dVar, function12);
        }
    }

    public final StorylyListRecyclerView getStorylyListRecyclerView() {
        com.appsamurai.storyly.storylylist.j jVar = this.n;
        if (jVar == null) {
            return null;
        }
        StorylyListRecyclerView storylyListRecyclerView = get_storylyListRecyclerView();
        if (storylyListRecyclerView != null) {
            return storylyListRecyclerView;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        StorylyListRecyclerView storylyListRecyclerView2 = new StorylyListRecyclerView(context, getStorylyInit().getConfig(), jVar, getStorylyTracker(), getLocalizationManager());
        storylyListRecyclerView2.setOnStorylyGroupSelected$storyly_release(new s());
        storylyListRecyclerView2.setOnStorylyViewVisibilityCheck$storyly_release(new t());
        storylyListRecyclerView2.setOnBarViewed$storyly_release(new u());
        set_storylyListRecyclerView(storylyListRecyclerView2);
        return storylyListRecyclerView2;
    }

    public final boolean openStory(Uri payload) {
        Intrinsics.checkNotNullParameter(payload, "");
        UrlQuerySanitizer urlQuerySanitizer = new UrlQuerySanitizer(payload.toString());
        final String value = urlQuerySanitizer.getValue("g");
        if (value == null) {
            value = null;
        }
        if (value == null) {
            return false;
        }
        String value2 = urlQuerySanitizer.getValue("s");
        final String str = value2 != null ? value2 : null;
        PlayMode.Companion companion = PlayMode.INSTANCE;
        String value3 = urlQuerySanitizer.getValue("play");
        if (value3 == null) {
            value3 = "default";
        }
        final PlayMode fromValue = companion.getFromValue(value3);
        this.f31o = payload;
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.appsamurai.storyly.StorylyView$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                StorylyView.b(this.f$0, value, str, fromValue);
            }
        });
        return true;
    }

    public final void pauseStory(Integer animationResId) {
        this.v = true;
        com.appsamurai.storyly.storylypresenter.b bVar = this.s;
        if (bVar != null) {
            bVar.a(true, animationResId);
        }
    }

    public static final void b(StorylyView storylyView, String str, String str2, PlayMode playMode) {
        Intrinsics.checkNotNullParameter(storylyView, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(playMode, "");
        storylyView.openStory(str, str2, playMode);
    }

    public final void dismissExternalActionView() {
        com.appsamurai.storyly.storylypresenter.b bVar;
        View view;
        if (!this.u || (bVar = this.s) == null || (view = bVar.f) == null) {
            return;
        }
        bVar.e.c.removeView(view);
        bVar.b();
        bVar.f = null;
    }

    public final void showExternalActionView(View externalActionView) {
        com.appsamurai.storyly.storylypresenter.b bVar;
        Intrinsics.checkNotNullParameter(externalActionView, "");
        if (!this.u || (bVar = this.s) == null) {
            return;
        }
        Intrinsics.checkNotNullParameter(externalActionView, "");
        if (bVar.f == null) {
            bVar.f = externalActionView;
            bVar.d().d();
            bVar.d().a();
            bVar.e.c.addView(externalActionView, -1, -1);
        }
    }

    public final void resumeStory(final Integer animationResId) {
        if (this.v) {
            this.v = false;
            final com.appsamurai.storyly.storylypresenter.b bVar = this.s;
            if (bVar == null) {
                return;
            }
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.appsamurai.storyly.StorylyView$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    StorylyView.a(this.f$0, bVar, animationResId);
                }
            });
        }
    }

    public static final class b extends View.BaseSavedState {
        public static final a CREATOR = new a();
        public int a;
        public String b;

        public static final class a implements Parcelable.Creator<b> {
            @Override // android.os.Parcelable.Creator
            public final b createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "");
                return new b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final b[] newArray(int i) {
                return new b[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Parcel parcel) {
            super(parcel);
            Intrinsics.checkNotNullParameter(parcel, "");
            this.a = -1;
            this.b = "";
            this.a = parcel.readInt();
            this.b = parcel.readString();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            Intrinsics.checkNotNullParameter(parcel, "");
            super.writeToParcel(parcel, i);
            parcel.writeString(this.b);
            parcel.writeInt(this.a);
        }

        public b(Parcelable parcelable) {
            super(parcelable);
            this.a = -1;
            this.b = "";
        }
    }

    public static final class e extends Lambda implements Function0<Unit> {
        public final /* synthetic */ List<STRProductItem> a;
        public final /* synthetic */ StorylyView b;

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            List<STRProductItem> list = this.a;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : list) {
                String productGroupId = ((STRProductItem) obj).getProductGroupId();
                Object arrayList = linkedHashMap.get(productGroupId);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(productGroupId, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            this.b.getStorylyDataManager().a(linkedHashMap);
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(List<STRProductItem> list, StorylyView storylyView) {
            super(0);
            this.a = list;
            this.b = storylyView;
        }
    }

    public final void a(i0 i0Var) {
        q0 q0Var;
        o0 o0VarA;
        List<q0> list;
        Object next;
        m0 m0Var = (m0) CollectionsKt.firstOrNull((List) i0Var.f);
        if (m0Var == null || (o0VarA = m0Var.a()) == null || (list = o0VarA.a) == null) {
            q0Var = null;
        } else {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                q0 q0Var2 = (q0) next;
                if ((q0Var2 == null ? null : q0Var2.j) instanceof c1) {
                    break;
                }
            }
            q0Var = (q0) next;
        }
        p0 p0Var = q0Var == null ? null : q0Var.j;
        c1 c1Var = p0Var instanceof c1 ? (c1) p0Var : null;
        String str = c1Var == null ? null : c1Var.e;
        o0 o0VarA2 = m0Var == null ? null : m0Var.a();
        if (o0VarA2 != null) {
            o0VarA2.b = str;
        }
        Iterator<T> it2 = i0Var.f.iterator();
        while (it2.hasNext()) {
            ((m0) it2.next()).p = true;
        }
        getSeenStateSharedPreferencesManager().a(CollectionsKt.listOf(i0Var));
        com.appsamurai.storyly.data.managers.processing.g.a(getStorylyDataManager(), com.appsamurai.storyly.data.managers.processing.f.SeenStateUpdate, null, null, 6);
        m0 m0Var2 = (m0) CollectionsKt.firstOrNull((List) i0Var.f);
        if (m0Var2 != null) {
            Story storyB = m0Var2.b();
            StorylyListener storylyListener = getStorylyListener();
            if (storylyListener != null) {
                storylyListener.storylyActionClicked(this, storyB);
            }
        }
    }

    public final void a(boolean z2) {
        getSizeResolver().a(getStorylyInit().getConfig(), getStorylyInit().getConfig().getStorylyStyle(), new com.appsamurai.storyly.storylylist.n(getWidth(), getHeight()), z2);
    }

    public final void a() {
        StorylyListRecyclerView storylyListRecyclerView = getStorylyListRecyclerView();
        if (storylyListRecyclerView != null) {
            storylyListRecyclerView.d();
        }
        if (!this.v) {
            com.appsamurai.storyly.data.managers.storage.d seenStateSharedPreferencesManager = getSeenStateSharedPreferencesManager();
            com.appsamurai.storyly.storylypresenter.b bVar = this.s;
            List<i0> listC = bVar == null ? null : bVar.c();
            if (listC == null) {
                listC = CollectionsKt.emptyList();
            }
            seenStateSharedPreferencesManager.a(listC);
            com.appsamurai.storyly.data.managers.processing.g.a(getStorylyDataManager(), com.appsamurai.storyly.data.managers.processing.f.SeenStateUpdate, null, null, 6);
            getAdViewManager().a();
        }
        StorylyDialogFragment storylyDialogFragment = this.t;
        if (storylyDialogFragment != null) {
            storylyDialogFragment.dismissAllFragments();
        }
        this.t = null;
        b();
        this.u = false;
        StorylyListener storylyListener = this.storylyListener;
        if (storylyListener != null) {
            storylyListener.storylyStoryDismissed(this);
        }
        if (this.v) {
            return;
        }
        this.s = null;
        getStorylyDataManager().a((Function1<? super STRCart, Unit>) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(StorylyView storylyView, com.appsamurai.storyly.data.managers.processing.f fVar, Function0 function0, Function0 function02, int i2) {
        if ((i2 & 2) != 0) {
            function0 = null;
        }
        if ((i2 & 4) != 0) {
            function02 = null;
        }
        storylyView.getStorylyDataManager().a(fVar, function0, new com.appsamurai.storyly.c(storylyView, function02));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(StorylyView storylyView, f0 f0Var, List list, com.appsamurai.storyly.data.managers.processing.f fVar) {
        Intrinsics.checkNotNullParameter(storylyView, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(fVar, "");
        storylyView.getStorylyInit().getConfig().setStorylyStyle$storyly_release(f0Var == null ? null : f0Var.e);
        int i2 = 0;
        storylyView.a(false);
        com.appsamurai.storyly.log.a aVar = com.appsamurai.storyly.log.a.a;
        StringBuilder sb = new StringBuilder("Updating storyly view, sg count: ");
        sb.append(list.size());
        sb.append(", sg ids: ");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            i0 i0Var = (i0) it.next();
            arrayList.add(i0Var == null ? null : i0Var.a);
        }
        sb.append(arrayList);
        aVar.a(sb.toString());
        StorylyListRecyclerView storylyListRecyclerView = storylyView.getStorylyListRecyclerView();
        if (storylyListRecyclerView != null) {
            storylyListRecyclerView.setStorylyAdapterData$storyly_release(list);
        }
        com.appsamurai.storyly.storylypresenter.b bVar = storylyView.s;
        if (bVar != 0 && bVar.isShowing()) {
            PlayMode playMode = bVar.c;
            if (playMode == null) {
                playMode = PlayMode.Default;
            }
            if (fVar == com.appsamurai.storyly.data.managers.processing.f.ConditionalDataUpdate && playMode == PlayMode.Default) {
                Intrinsics.checkNotNullParameter(list, "");
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    i0 i0Var2 = (i0) it2.next();
                    if (i0Var2 != null) {
                        arrayList2.add(i0Var2);
                    }
                }
                List<i0> listC = bVar.c();
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listC, 10));
                Iterator<T> it3 = listC.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(((i0) it3.next()).a);
                }
                ArrayList<i0> arrayList4 = new ArrayList();
                for (Object obj : arrayList2) {
                    if (!arrayList3.contains(((i0) obj).a)) {
                        arrayList4.add(obj);
                    }
                }
                List<i0> listC2 = bVar.c();
                ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listC2, 10));
                Iterator<T> it4 = listC2.iterator();
                while (it4.hasNext()) {
                    arrayList5.add((i0) it4.next());
                }
                List mutableList = CollectionsKt.toMutableList((Collection) arrayList5);
                ArrayList<Pair> arrayList6 = new ArrayList();
                for (Object obj2 : mutableList) {
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    i0 i0Var3 = (i0) obj2;
                    if (i0Var3.m) {
                        arrayList6.add(new Pair(Integer.valueOf(i2), i0Var3));
                    }
                    i2++;
                }
                ArrayList arrayList7 = new ArrayList();
                for (Object obj3 : mutableList) {
                    if (!((i0) obj3).m) {
                        arrayList7.add(obj3);
                    }
                }
                List mutableList2 = CollectionsKt.toMutableList((Collection) arrayList7);
                for (i0 i0Var4 : arrayList4) {
                    Integer num = i0Var4.f44x;
                    if (num == null) {
                        mutableList2.add(i0Var4);
                    } else {
                        int iIntValue = num.intValue();
                        if (iIntValue >= mutableList2.size()) {
                            mutableList2.add(i0Var4);
                        } else {
                            mutableList2.add(iIntValue, i0Var4);
                        }
                    }
                }
                for (Pair pair : arrayList6) {
                    if (((Number) pair.getFirst()).intValue() >= mutableList2.size()) {
                        mutableList2.add(pair.getSecond());
                    } else {
                        mutableList2.add(((Number) pair.getFirst()).intValue(), pair.getSecond());
                    }
                }
                bVar.a((List<i0>) mutableList2);
            }
        }
    }

    public static final void a(List list, com.appsamurai.storyly.data.managers.network.f fVar, StorylyView storylyView) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(fVar, "");
        Intrinsics.checkNotNullParameter(storylyView, "");
        com.appsamurai.storyly.log.a aVar = com.appsamurai.storyly.log.a.a;
        StringBuilder sb = new StringBuilder("Sending storyly loaded callback, sg count: ");
        sb.append(list.size());
        sb.append(", sg ids: ");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((StoryGroup) it.next()).getUniqueId());
        }
        sb.append(arrayList);
        sb.append(", source: ");
        sb.append(fVar.a().name());
        sb.append('}');
        aVar.a(sb.toString());
        StorylyListener storylyListener = storylyView.getStorylyListener();
        if (storylyListener != null) {
            storylyListener.storylyLoaded(storylyView, list, fVar.a());
        }
        a aVar2 = storylyView.p;
        if (aVar2 != null) {
            storylyView.a(aVar2.a, aVar2.b, aVar2.c, aVar2.d);
        }
    }

    public final void a(List<i0> list, com.appsamurai.storyly.data.managers.processing.f fVar, final com.appsamurai.storyly.data.managers.network.f fVar2, long j2) {
        if (!getOnScreenEventSharedPreferences().b(getStorylyInit().getStorylyId())) {
            getOnScreenEventSharedPreferences().c(getStorylyInit().getStorylyId());
            getStorylyTracker().b(com.appsamurai.storyly.analytics.a.N, null, null, null, null, (2008 & 32) != 0 ? null : null, null, null, null, null, null);
        }
        if (!getLoadCompletedEventSharedPreferences().a(fVar, getStorylyInit().getStorylyId())) {
            getLoadCompletedEventSharedPreferences().a(Long.valueOf(j2), fVar, getStorylyInit().getStorylyId());
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder, "d_s", fVar2.a);
            JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder, "r_t", fVar.name());
            JsonElementBuildersKt.IsEnabledMessage(jsonObjectBuilder, "p_d", Long.valueOf(System.currentTimeMillis() - j2));
            getStorylyTracker().b(com.appsamurai.storyly.analytics.a.O, null, null, null, null, (2008 & 32) != 0 ? null : new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), null, null, null, null, null);
        }
        final ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((i0) it.next()).e());
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.appsamurai.storyly.StorylyView$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                StorylyView.a(arrayList, fVar2, this);
            }
        });
        if ((!getStorylyDataManager().j().isEmpty()) && fVar == com.appsamurai.storyly.data.managers.processing.f.StorylyData) {
            a(this, com.appsamurai.storyly.data.managers.processing.f.ProductFallbackUpdate, (Function0) null, new g(), 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void a(StorylyView storylyView, int i2, List list, PlayMode playMode, Integer num, boolean z2, int i3) {
        List list2 = (i3 & 2) != 0 ? null : list;
        PlayMode playMode2 = (i3 & 4) != 0 ? null : playMode;
        Integer num2 = (i3 & 8) != 0 ? null : num;
        if ((i3 & 16) != 0) {
            z2 = false;
        }
        storylyView.a(i2, (List<i0>) list2, playMode2, num2, z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x012e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(final int r24, java.util.List<com.appsamurai.storyly.data.i0> r25, final com.appsamurai.storyly.PlayMode r26, java.lang.Integer r27, boolean r28) {
        /*
            Method dump skipped, instruction units count: 625
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.StorylyView.a(int, java.util.List, com.appsamurai.storyly.PlayMode, java.lang.Integer, boolean):void");
    }

    public static final void a(StorylyView storylyView, List list, PlayMode playMode, int i2, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(storylyView, "");
        Intrinsics.checkNotNullParameter(list, "");
        StorylyListener storylyListener = storylyView.getStorylyListener();
        if (storylyListener != null) {
            storylyListener.storylyStoryShown(storylyView);
        }
        com.appsamurai.storyly.storylypresenter.b bVar = storylyView.s;
        if (bVar != null) {
            bVar.a(CollectionsKt.toMutableList((Collection) list));
        }
        com.appsamurai.storyly.storylypresenter.b bVar2 = storylyView.s;
        if (bVar2 != null) {
            bVar2.c = playMode;
        }
        if (bVar2 != null) {
            bVar2.a(Integer.valueOf(i2));
        }
        com.appsamurai.storyly.storylypresenter.b bVar3 = storylyView.s;
        if (bVar3 != null) {
            bVar3.setOnShowListener(null);
        }
    }

    public static final void a(StorylyView storylyView, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(storylyView, "");
        storylyView.a();
        com.appsamurai.storyly.storylypresenter.b bVar = storylyView.s;
        if (bVar != null) {
            bVar.setOnDismissListener(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:196:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x01db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(java.lang.String r25, java.lang.String r26, com.appsamurai.storyly.PlayMode r27, boolean r28) {
        /*
            Method dump skipped, instruction units count: 499
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.StorylyView.a(java.lang.String, java.lang.String, com.appsamurai.storyly.PlayMode, boolean):boolean");
    }

    public static final void a(StorylyView storylyView, com.appsamurai.storyly.storylypresenter.b bVar, Integer num) {
        Intrinsics.checkNotNullParameter(storylyView, "");
        Intrinsics.checkNotNullParameter(bVar, "");
        if (storylyView.u) {
            return;
        }
        Integer numValueOf = Integer.valueOf(CollectionsKt.indexOf((List<? extends i0>) bVar.c(), (i0) com.appsamurai.storyly.util.f.a(bVar.d().getStorylyGroupItems(), bVar.d().getSelectedStorylyGroupIndex())));
        if (numValueOf != null) {
            a(storylyView, numValueOf.intValue(), null, null, num, true, 6);
        }
    }

    public static final void a(StorylyView storylyView, String str, String str2, PlayMode playMode) {
        Intrinsics.checkNotNullParameter(storylyView, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(playMode, "");
        storylyView.a(str, str2, playMode, false);
    }

    public final void setStorylyProductListener(StorylyProductListener storylyProductListener) {
        this.storylyProductListener = storylyProductListener;
    }

    public final void setStorylyListener(StorylyListener storylyListener) {
        this.storylyListener = storylyListener;
    }

    public final void setStorylyAdViewProvider(StorylyAdViewProvider storylyAdViewProvider) {
        this.storylyAdViewProvider = storylyAdViewProvider;
    }

    public final void setActivity(WeakReference<Activity> weakReference) {
        this.activity = weakReference;
    }

    public final boolean openStory(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        return openStory$default(this, str, str2, null, 4, null);
    }

    public final boolean openStory(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        return openStory$default(this, str, null, null, 6, null);
    }

    public final StorylyProductListener getStorylyProductListener() {
        return this.storylyProductListener;
    }

    public final StorylyLogListener getStorylyLogListener() {
        return this.storylyLogListener;
    }

    public final StorylyListener getStorylyListener() {
        return this.storylyListener;
    }

    public static final class a {
        public final String a;
        public final String b;
        public final PlayMode c;
        public final boolean d;

        public a(String str, String str2, PlayMode playMode, boolean z) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(playMode, "");
            this.a = str;
            this.b = str2;
            this.c = playMode;
            this.d = z;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("OpenStoryRequest(storyGroupId=");
            sb.append(this.a);
            sb.append(", storyId=");
            sb.append((Object) this.b);
            sb.append(", play=");
            sb.append(this.c);
            sb.append(", internalCall=");
            sb.append(this.d);
            sb.append(')');
            return sb.toString();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v1, types: [int] */
        /* JADX WARN: Type inference failed for: r3v2 */
        /* JADX WARN: Type inference failed for: r3v3 */
        public final int hashCode() {
            int iHashCode = this.a.hashCode();
            String str = this.b;
            int iHashCode2 = str == null ? 0 : str.hashCode();
            int iHashCode3 = this.c.hashCode();
            boolean z = this.d;
            ?? r3 = z;
            if (z) {
                r3 = 1;
            }
            return (((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + r3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.a, aVar.a) && Intrinsics.areEqual(this.b, aVar.b) && this.c == aVar.c && this.d == aVar.d;
        }
    }

    public final StorylyAdViewProvider getStorylyAdViewProvider() {
        return this.storylyAdViewProvider;
    }

    public final WeakReference<Activity> getActivity() {
        return this.activity;
    }

    public final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[StoryGroupType.values().length];
            iArr[StoryGroupType.Redirect.ordinal()] = 1;
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[StorylyEvent.values().length];
            iArr2[StorylyEvent.StoryProductUpdated.ordinal()] = 1;
            iArr2[StorylyEvent.StoryProductAdded.ordinal()] = 2;
            iArr2[StorylyEvent.StoryProductRemoved.ordinal()] = 3;
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[PlayMode.values().length];
            iArr3[PlayMode.StoryGroup.ordinal()] = 1;
            iArr3[PlayMode.Story.ordinal()] = 2;
            iArr3[PlayMode.Default.ordinal()] = 3;
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    public static final class d extends Lambda implements Function0<com.appsamurai.storyly.data.managers.ad.c> {
        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.data.managers.ad.c invoke() {
            return new com.appsamurai.storyly.data.managers.ad.c(new com.appsamurai.storyly.a(StorylyView.this), new com.appsamurai.storyly.b(StorylyView.this));
        }

        public d() {
            super(0);
        }
    }

    public static final class f extends Lambda implements Function0<com.appsamurai.storyly.data.managers.storage.b> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.data.managers.storage.b invoke() {
            return new com.appsamurai.storyly.data.managers.storage.b(this.a, null, 2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class h extends Lambda implements Function0<com.appsamurai.storyly.localization.a> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.localization.a invoke() {
            return new com.appsamurai.storyly.localization.a(this.a);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class i extends Lambda implements Function0<com.appsamurai.storyly.data.managers.storage.c> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.data.managers.storage.c invoke() {
            return new com.appsamurai.storyly.data.managers.storage.c(this.a, null, 2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class j extends Lambda implements Function0<com.appsamurai.storyly.data.managers.storage.d> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.data.managers.storage.d invoke() {
            return new com.appsamurai.storyly.data.managers.storage.d(this.a, null, 2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class l extends Lambda implements Function0<Unit> {
        public final /* synthetic */ List<i0> b;
        public final /* synthetic */ PlayMode c;
        public final /* synthetic */ int d;
        public final /* synthetic */ StorylyDialogFragment e;

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            StorylyListener storylyListener = StorylyView.this.getStorylyListener();
            if (storylyListener != null) {
                storylyListener.storylyStoryShown(StorylyView.this);
            }
            com.appsamurai.storyly.storylypresenter.b bVar = StorylyView.this.s;
            if (bVar != null) {
                bVar.a(CollectionsKt.toMutableList((Collection) this.b));
            }
            com.appsamurai.storyly.storylypresenter.b bVar2 = StorylyView.this.s;
            if (bVar2 != null) {
                bVar2.c = this.c;
            }
            com.appsamurai.storyly.storylypresenter.b bVar3 = StorylyView.this.s;
            if (bVar3 != null) {
                bVar3.a(Integer.valueOf(this.d));
            }
            this.e.setOnFragmentStart$storyly_release(null);
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(List<i0> list, PlayMode playMode, int i, StorylyDialogFragment storylyDialogFragment) {
            super(0);
            this.b = list;
            this.c = playMode;
            this.d = i;
            this.e = storylyDialogFragment;
        }
    }

    public static final class m extends Lambda implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            StorylyView.this.a();
            return Unit.INSTANCE;
        }

        public m() {
            super(0);
        }
    }

    public static final class n extends Lambda implements Function0<c0> {
        @Override // kotlin.jvm.functions.Function0
        public final c0 invoke() {
            c0 c0Var = new c0();
            c0Var.g = new com.appsamurai.storyly.m(StorylyView.this, c0Var);
            return c0Var;
        }

        public n() {
            super(0);
        }
    }

    public static final class q extends Lambda implements Function0<com.appsamurai.storyly.data.managers.processing.g> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ StorylyView b;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.data.managers.processing.g invoke() {
            com.appsamurai.storyly.data.managers.processing.g gVar = new com.appsamurai.storyly.data.managers.processing.g(this.a, this.b.getStorylyInit(), this.b.getStorylyTracker());
            StorylyView storylyView = this.b;
            gVar.i = new com.appsamurai.storyly.n(storylyView);
            gVar.h = new com.appsamurai.storyly.o(storylyView);
            gVar.g = new com.appsamurai.storyly.p(storylyView);
            return gVar;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(Context context, StorylyView storylyView) {
            super(0);
            this.a = context;
            this.b = storylyView;
        }
    }

    public static final class r extends Lambda implements Function1<com.appsamurai.storyly.data.managers.processing.f, Unit> {
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(com.appsamurai.storyly.data.managers.processing.f fVar) {
            com.appsamurai.storyly.data.managers.processing.f fVar2 = fVar;
            Intrinsics.checkNotNullParameter(fVar2, "");
            com.appsamurai.storyly.log.a aVar = com.appsamurai.storyly.log.a.a;
            StringBuilder sb = new StringBuilder("Data update requested storylyId: ");
            sb.append(StorylyView.this.getStorylyInit().getStorylyId());
            sb.append(", request type: ");
            sb.append(fVar2);
            sb.append(", labels: ");
            sb.append(StorylyView.this.getStorylyInit().getConfig().getLabels());
            sb.append(", user data: ");
            sb.append(StorylyView.this.getStorylyInit().getConfig().getUserData().keySet());
            sb.append(", custom parameter: ");
            sb.append((Object) StorylyView.this.getStorylyInit().getConfig().getCustomParameter());
            aVar.a(sb.toString());
            StorylyView.a(StorylyView.this, fVar2, (Function0) null, (Function0) null, 6);
            return Unit.INSTANCE;
        }

        public r() {
            super(1);
        }
    }

    public static final class s extends Lambda implements Function2<i0, Integer, Unit> {
        @Override // kotlin.jvm.functions.Function2
        public final Unit invoke(i0 i0Var, Integer num) {
            i0 i0Var2 = i0Var;
            int iIntValue = num.intValue();
            Intrinsics.checkNotNullParameter(i0Var2, "");
            StorylyView.access$handleStoryGroupClick(StorylyView.this, i0Var2, iIntValue);
            return Unit.INSTANCE;
        }

        public s() {
            super(2);
        }
    }

    public static final class t extends Lambda implements Function0<Boolean> {
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(StorylyView.this.getVisibilityChecker().c());
        }

        public t() {
            super(0);
        }
    }

    public static final class u extends Lambda implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            StorylyView.this.getStorylyDataManager().k();
            return Unit.INSTANCE;
        }

        public u() {
            super(0);
        }
    }

    public static final class v extends Lambda implements Function0<com.appsamurai.storyly.analytics.f> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ StorylyView b;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.analytics.f invoke() {
            return new com.appsamurai.storyly.analytics.f(this.a, new com.appsamurai.storyly.q(this.b), new com.appsamurai.storyly.s(this.b));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(Context context, StorylyView storylyView) {
            super(0);
            this.a = context;
            this.b = storylyView;
        }
    }

    public static final class w extends Lambda implements Function0<com.appsamurai.storyly.analytics.c> {
        public final /* synthetic */ Context b;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.analytics.c invoke() {
            com.appsamurai.storyly.analytics.c cVar = new com.appsamurai.storyly.analytics.c();
            StorylyView storylyView = StorylyView.this;
            cVar.e = new com.appsamurai.storyly.t(storylyView, this.b);
            cVar.f = new com.appsamurai.storyly.u(storylyView);
            return cVar;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(Context context) {
            super(0);
            this.b = context;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StorylyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StorylyView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
