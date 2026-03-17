package com.appsamurai.storyly.verticalfeed;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.provider.FontRequest;
import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.text.FontRequestEmojiCompatConfig;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.Story;
import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.StoryGroup;
import com.appsamurai.storyly.ad.StorylyAdViewProvider;
import com.appsamurai.storyly.analytics.StorylyEvent;
import com.appsamurai.storyly.data.f0;
import com.appsamurai.storyly.data.i0;
import com.appsamurai.storyly.data.managers.product.STRCart;
import com.appsamurai.storyly.data.managers.product.STRCartItem;
import com.appsamurai.storyly.data.managers.product.STRProductInformation;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.appsamurai.storyly.verticalfeed.StorylyVerticalFeedPresenterView;
import com.appsamurai.storyly.verticalfeed.group.g;
import com.appsamurai.storyly.verticalfeed.listener.StorylyVerticalFeedPresenterListener;
import com.appsamurai.storyly.verticalfeed.listener.StorylyVerticalFeedPresenterProductListener;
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
import kotlin.collections.IndexedValue;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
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

/* JADX INFO: loaded from: classes9.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\r¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001c\u001a\u00020\r2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\n¢\u0006\u0004\b\u001c\u0010\u000fJ\u001b\u0010\u001d\u001a\u00020\r2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\n¢\u0006\u0004\b\u001d\u0010\u000fJ\u0015\u0010 \u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\r¢\u0006\u0004\b\"\u0010\u0019J\r\u0010#\u001a\u00020\r¢\u0006\u0004\b#\u0010\u0019R\"\u0010+\u001a\u00020$8\u0001@\u0001X\u0080\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u00101\u001a\u00020\u00108\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u0010\u0013R+\u0010:\u001a\u0002022\u0006\u00103\u001a\u0002028G@GX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R$\u0010B\u001a\u0004\u0018\u00010;8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR$\u0010J\u001a\u0004\u0018\u00010C8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR$\u0010R\u001a\u0004\u0018\u00010K8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u001b\u0010X\u001a\u00020S8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u001b\u0010]\u001a\u00020Y8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010U\u001a\u0004\b[\u0010\\R\u001b\u0010b\u001a\u00020^8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b_\u0010U\u001a\u0004\b`\u0010aR\u001b\u0010g\u001a\u00020c8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\bd\u0010U\u001a\u0004\be\u0010fR\u001b\u0010l\u001a\u00020h8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\bi\u0010U\u001a\u0004\bj\u0010kR\u001b\u0010q\u001a\u00020m8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\bn\u0010U\u001a\u0004\bo\u0010pR/\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u00103\u001a\u0004\u0018\u00010\u001e8C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\br\u00105\u001a\u0004\bs\u0010t\"\u0004\bu\u0010!R7\u0010z\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\bv\u00105\u001a\u0004\bw\u0010x\"\u0004\by\u0010\u000fR\u001b\u0010\u007f\u001a\u00020{8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b|\u0010U\u001a\u0004\b}\u0010~R \u0010\u0084\u0001\u001a\u00030\u0080\u00018CX\u0083\u0084\u0002¢\u0006\u000f\n\u0005\b\u0081\u0001\u0010U\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R \u0010\u0089\u0001\u001a\u00030\u0085\u00018CX\u0083\u0084\u0002¢\u0006\u000f\n\u0005\b\u0086\u0001\u0010U\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R \u0010\u008e\u0001\u001a\u00030\u008a\u00018CX\u0083\u0084\u0002¢\u0006\u000f\n\u0005\b\u008b\u0001\u0010U\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R3\u0010\u0097\u0001\u001a\f\u0012\u0005\u0012\u00030\u0090\u0001\u0018\u00010\u008f\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0018\u0010\u009b\u0001\u001a\u00030\u0098\u00018CX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001R.\u0010¡\u0001\u001a\u0004\u0018\u00010\u00062\t\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u00068A@AX\u0080\u000e¢\u0006\u0010\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001\"\u0006\b\u009f\u0001\u0010 \u0001"}, d2 = {"Lcom/appsamurai/storyly/verticalfeed/StorylyVerticalFeedPresenterView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "Lcom/appsamurai/storyly/data/i0;", "groupItems", "", "updateStorylyGroupItems$storyly_release", "(Ljava/util/List;)V", "", "hasWindowFocus", "onWindowFocusChanged", "(Z)V", "", "groupId", TtmlNode.TEXT_EMPHASIS_MARK_OPEN, "(Ljava/lang/String;)Z", "refresh", "()V", "Lcom/appsamurai/storyly/data/managers/product/STRProductItem;", "products", "hydrateProducts", "hydrateWishlist", "Lcom/appsamurai/storyly/data/managers/product/STRCart;", "cart", "updateCart", "(Lcom/appsamurai/storyly/data/managers/product/STRCart;)V", CoreConstants.EventDataKeys.Lifecycle.LIFECYCLE_PAUSE, "play", "Lcom/appsamurai/storyly/databinding/u;", "a", "Lcom/appsamurai/storyly/databinding/u;", "getBinding$storyly_release", "()Lcom/appsamurai/storyly/databinding/u;", "setBinding$storyly_release", "(Lcom/appsamurai/storyly/databinding/u;)V", "binding", "b", "Z", "isPaused$storyly_release", "()Z", "setPaused$storyly_release", "isPaused", "Lcom/appsamurai/storyly/verticalfeed/StorylyVerticalFeedInit;", "<set-?>", com.appsamurai.storyly.util.ui.blur.c.c, "Lkotlin/properties/ReadWriteProperty;", "getStorylyVerticalFeedInit", "()Lcom/appsamurai/storyly/verticalfeed/StorylyVerticalFeedInit;", "setStorylyVerticalFeedInit", "(Lcom/appsamurai/storyly/verticalfeed/StorylyVerticalFeedInit;)V", "storylyVerticalFeedInit", "Lcom/appsamurai/storyly/verticalfeed/listener/StorylyVerticalFeedPresenterListener;", "d", "Lcom/appsamurai/storyly/verticalfeed/listener/StorylyVerticalFeedPresenterListener;", "getStorylyVerticalFeedListener", "()Lcom/appsamurai/storyly/verticalfeed/listener/StorylyVerticalFeedPresenterListener;", "setStorylyVerticalFeedListener", "(Lcom/appsamurai/storyly/verticalfeed/listener/StorylyVerticalFeedPresenterListener;)V", "storylyVerticalFeedListener", "Lcom/appsamurai/storyly/verticalfeed/listener/StorylyVerticalFeedPresenterProductListener;", "e", "Lcom/appsamurai/storyly/verticalfeed/listener/StorylyVerticalFeedPresenterProductListener;", "getStorylyVerticalFeedProductListener", "()Lcom/appsamurai/storyly/verticalfeed/listener/StorylyVerticalFeedPresenterProductListener;", "setStorylyVerticalFeedProductListener", "(Lcom/appsamurai/storyly/verticalfeed/listener/StorylyVerticalFeedPresenterProductListener;)V", "storylyVerticalFeedProductListener", "Lcom/appsamurai/storyly/ad/StorylyAdViewProvider;", "f", "Lcom/appsamurai/storyly/ad/StorylyAdViewProvider;", "getStorylyVerticalFeedAdViewProvider", "()Lcom/appsamurai/storyly/ad/StorylyAdViewProvider;", "setStorylyVerticalFeedAdViewProvider", "(Lcom/appsamurai/storyly/ad/StorylyAdViewProvider;)V", "storylyVerticalFeedAdViewProvider", "Lcom/appsamurai/storyly/data/managers/storage/d;", "g", "Lkotlin/Lazy;", "getSeenStateSharedPreferencesManager", "()Lcom/appsamurai/storyly/data/managers/storage/d;", "seenStateSharedPreferencesManager", "Lcom/appsamurai/storyly/data/managers/storage/c;", "h", "getOnScreenEventSharedPreferences", "()Lcom/appsamurai/storyly/data/managers/storage/c;", "onScreenEventSharedPreferences", "Lcom/appsamurai/storyly/data/managers/storage/b;", "i", "getLoadCompletedEventSharedPreferences", "()Lcom/appsamurai/storyly/data/managers/storage/b;", "loadCompletedEventSharedPreferences", "Lcom/appsamurai/storyly/data/managers/ad/c;", "j", "getAdViewManager", "()Lcom/appsamurai/storyly/data/managers/ad/c;", "adViewManager", "Lcom/appsamurai/storyly/data/managers/processing/g;", "k", "getReelsDataManager", "()Lcom/appsamurai/storyly/data/managers/processing/g;", "reelsDataManager", "Lcom/appsamurai/storyly/analytics/c;", "l", "getVisibilityChecker", "()Lcom/appsamurai/storyly/analytics/c;", "visibilityChecker", "m", "getCart", "()Lcom/appsamurai/storyly/data/managers/product/STRCart;", "setCart", "n", "getStorylyGroupItems", "()Ljava/util/List;", "setStorylyGroupItems", "storylyGroupItems", "Lcom/appsamurai/storyly/verticalfeed/reelslist/p;", TtmlNode.TAG_P, "getReelsTutorialView", "()Lcom/appsamurai/storyly/verticalfeed/reelslist/p;", "reelsTutorialView", "Lcom/appsamurai/storyly/data/managers/storage/f;", "q", "getTutorialEventSharedPreferences", "()Lcom/appsamurai/storyly/data/managers/storage/f;", "tutorialEventSharedPreferences", "Lcom/appsamurai/storyly/analytics/f;", "r", "getReelsTracker", "()Lcom/appsamurai/storyly/analytics/f;", "reelsTracker", "Lcom/appsamurai/storyly/localization/a;", "s", "getLocalizationManager", "()Lcom/appsamurai/storyly/localization/a;", "localizationManager", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "t", "Ljava/lang/ref/WeakReference;", "getActivity", "()Ljava/lang/ref/WeakReference;", "setActivity", "(Ljava/lang/ref/WeakReference;)V", "activity", "Lcom/appsamurai/storyly/verticalfeed/group/b;", "getStorylyGroupRecyclerView", "()Lcom/appsamurai/storyly/verticalfeed/group/b;", "storylyGroupRecyclerView", "value", "getSelectedStorylyGroupIndex$storyly_release", "()Ljava/lang/Integer;", "setSelectedStorylyGroupIndex$storyly_release", "(Ljava/lang/Integer;)V", "selectedStorylyGroupIndex"}, k = 1, mv = {1, 5, 1})
public final class StorylyVerticalFeedPresenterView extends FrameLayout {
    public static final /* synthetic */ KProperty<Object>[] u = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(StorylyVerticalFeedPresenterView.class, "storylyVerticalFeedInit", "getStorylyVerticalFeedInit()Lcom/appsamurai/storyly/verticalfeed/StorylyVerticalFeedInit;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(StorylyVerticalFeedPresenterView.class, "cart", "getCart()Lcom/appsamurai/storyly/data/managers/product/STRCart;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(StorylyVerticalFeedPresenterView.class, "storylyGroupItems", "getStorylyGroupItems()Ljava/util/List;", 0))};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public com.appsamurai.storyly.databinding.u binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public boolean isPaused;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ReadWriteProperty storylyVerticalFeedInit;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public StorylyVerticalFeedPresenterListener storylyVerticalFeedListener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public StorylyVerticalFeedPresenterProductListener storylyVerticalFeedProductListener;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public StorylyAdViewProvider storylyVerticalFeedAdViewProvider;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Lazy seenStateSharedPreferencesManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Lazy onScreenEventSharedPreferences;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Lazy loadCompletedEventSharedPreferences;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy adViewManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy reelsDataManager;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Lazy visibilityChecker;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final ReadWriteProperty cart;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final ReadWriteProperty storylyGroupItems;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public com.appsamurai.storyly.verticalfeed.group.b f110o;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Lazy reelsTutorialView;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Lazy tutorialEventSharedPreferences;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Lazy reelsTracker;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Lazy localizationManager;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public WeakReference<Activity> activity;

    public static final class l extends EmojiCompat.InitCallback {
        @Override // androidx.emoji2.text.EmojiCompat.InitCallback
        public final void onFailed(Throwable th) {
            com.appsamurai.storyly.log.a.a.b(Intrinsics.stringPlus("EmojiCompat initialization failed:", th == null ? null : th.getLocalizedMessage()));
        }

        @Override // androidx.emoji2.text.EmojiCompat.InitCallback
        public final void onInitialized() {
            com.appsamurai.storyly.log.a.a.a("EmojiCompat initialized");
        }
    }

    public static final class m extends ObservableProperty<StorylyVerticalFeedInit> {
        public final /* synthetic */ StorylyVerticalFeedPresenterView a;
        public final /* synthetic */ Context b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(Object obj, StorylyVerticalFeedPresenterView storylyVerticalFeedPresenterView, Context context) {
            super(obj);
            this.a = storylyVerticalFeedPresenterView;
            this.b = context;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, StorylyVerticalFeedInit storylyVerticalFeedInit, StorylyVerticalFeedInit storylyVerticalFeedInit2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            if (StringsKt.isBlank(this.a.getStorylyVerticalFeedInit().getStorylyId())) {
                return;
            }
            StorylyVerticalFeedPresenterView.access$setupView(this.a);
            this.a.getStorylyVerticalFeedInit().getConfig().getProduct().setPriceFormatter$storyly_release(new com.appsamurai.storyly.util.formatter.e(this.b));
            this.a.getReelsTracker().a(this.a.getStorylyVerticalFeedInit());
            this.a.getReelsDataManager().a(this.a.getStorylyVerticalFeedInit());
            this.a.getLocalizationManager().a(this.a.getStorylyVerticalFeedInit().getConfig().getLanguage());
            this.a.getStorylyVerticalFeedInit().getConfig().setOnDataUpdate$storyly_release(this.a.new p());
            StorylyVerticalFeedPresenterView.a(this.a, com.appsamurai.storyly.data.managers.processing.f.StorylyLocalData, null, null, 6);
            StorylyVerticalFeedPresenterView.a(this.a, com.appsamurai.storyly.data.managers.processing.f.StorylyData, null, null, 6);
        }
    }

    public static final class n extends ObservableProperty<STRCart> {
        public final /* synthetic */ StorylyVerticalFeedPresenterView a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(Object obj, StorylyVerticalFeedPresenterView storylyVerticalFeedPresenterView) {
            super(null);
            this.a = storylyVerticalFeedPresenterView;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, STRCart sTRCart, STRCart sTRCart2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            STRCart sTRCart3 = sTRCart2;
            com.appsamurai.storyly.verticalfeed.group.b bVar = this.a.f110o;
            if (bVar != null) {
                bVar.setCart(sTRCart3);
            }
        }
    }

    public static final class o extends ObservableProperty<List<? extends i0>> {
        public final /* synthetic */ StorylyVerticalFeedPresenterView a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(Object obj, StorylyVerticalFeedPresenterView storylyVerticalFeedPresenterView) {
            super(obj);
            this.a = storylyVerticalFeedPresenterView;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, List<? extends i0> list, List<? extends i0> list2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            this.a.getStorylyGroupRecyclerView().setStorylyGroupItems(CollectionsKt.toMutableList((Collection) list2));
        }
    }

    public /* synthetic */ StorylyVerticalFeedPresenterView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    public static final void access$onVerticalFeedEvent(StorylyVerticalFeedPresenterView storylyVerticalFeedPresenterView, StorylyEvent storylyEvent, StoryGroup storyGroup, Story story, StoryComponent storyComponent) {
        StorylyVerticalFeedPresenterListener storylyVerticalFeedPresenterListener = storylyVerticalFeedPresenterView.storylyVerticalFeedListener;
        if (storylyVerticalFeedPresenterListener != null) {
            storylyVerticalFeedPresenterListener.verticalFeedEvent(storylyVerticalFeedPresenterView, com.appsamurai.storyly.analytics.b.a(storylyEvent), storyGroup == null ? null : com.appsamurai.storyly.analytics.b.a(storyGroup), story == null ? null : com.appsamurai.storyly.analytics.b.a(story), storyComponent != null ? com.appsamurai.storyly.analytics.b.a(storyComponent) : null);
        }
    }

    public static final void access$setupView(StorylyVerticalFeedPresenterView storylyVerticalFeedPresenterView) {
        if (storylyVerticalFeedPresenterView.getStorylyGroupRecyclerView().getParent() == null) {
            storylyVerticalFeedPresenterView.addView(storylyVerticalFeedPresenterView.binding.a);
            storylyVerticalFeedPresenterView.binding.c.addView(storylyVerticalFeedPresenterView.getStorylyGroupRecyclerView(), -1, -1);
            storylyVerticalFeedPresenterView.getStorylyGroupRecyclerView().setOnClosed$storyly_release(com.appsamurai.storyly.verticalfeed.p.a);
            storylyVerticalFeedPresenterView.getStorylyGroupRecyclerView().setOnCompleted$storyly_release(com.appsamurai.storyly.verticalfeed.q.a);
            storylyVerticalFeedPresenterView.getStorylyGroupRecyclerView().setOnDismissed$storyly_release(com.appsamurai.storyly.verticalfeed.r.a);
            storylyVerticalFeedPresenterView.getStorylyGroupRecyclerView().setOnProductsRequested$storyly_release(new com.appsamurai.storyly.verticalfeed.s(storylyVerticalFeedPresenterView.getReelsDataManager()));
            storylyVerticalFeedPresenterView.getStorylyGroupRecyclerView().setOnWishlistUpdate$storyly_release(new u(storylyVerticalFeedPresenterView));
            storylyVerticalFeedPresenterView.getStorylyGroupRecyclerView().setOnStorylyActionClicked$storyly_release(new v(storylyVerticalFeedPresenterView));
            storylyVerticalFeedPresenterView.getStorylyGroupRecyclerView().setOnStorylyGroupShown$storyly_release(new w(storylyVerticalFeedPresenterView));
            storylyVerticalFeedPresenterView.getStorylyGroupRecyclerView().setOnStorylyGroupStart$storyly_release(new x(storylyVerticalFeedPresenterView));
            storylyVerticalFeedPresenterView.getStorylyGroupRecyclerView().setStorylyTracker(storylyVerticalFeedPresenterView.getReelsTracker());
            com.appsamurai.storyly.verticalfeed.group.b storylyGroupRecyclerView = storylyVerticalFeedPresenterView.getStorylyGroupRecyclerView();
            FrameLayout frameLayout = storylyVerticalFeedPresenterView.binding.c;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "");
            storylyGroupRecyclerView.setBackgroundLayout(frameLayout);
            storylyVerticalFeedPresenterView.getStorylyGroupRecyclerView().setOnStoryLayerInteraction$storyly_release(new y(storylyVerticalFeedPresenterView));
            storylyVerticalFeedPresenterView.getStorylyGroupRecyclerView().setOnStoryConditionCheck$storyly_release(new com.appsamurai.storyly.verticalfeed.l(storylyVerticalFeedPresenterView.getReelsDataManager()));
            storylyVerticalFeedPresenterView.getStorylyGroupRecyclerView().setOnSwipe$storyly_release(new com.appsamurai.storyly.verticalfeed.n(storylyVerticalFeedPresenterView));
            if (!storylyVerticalFeedPresenterView.getTutorialEventSharedPreferences().b()) {
                storylyVerticalFeedPresenterView.getTutorialEventSharedPreferences().a("seen", Boolean.TRUE);
                FrameLayout frameLayout2 = storylyVerticalFeedPresenterView.binding.a;
                com.appsamurai.storyly.verticalfeed.reelslist.p reelsTutorialView = storylyVerticalFeedPresenterView.getReelsTutorialView();
                Class cls = Integer.TYPE;
                ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) ViewGroup.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, -1);
                Intrinsics.checkNotNullExpressionValue(layoutParams, "");
                Unit unit = Unit.INSTANCE;
                frameLayout2.addView(reelsTutorialView, layoutParams);
                storylyVerticalFeedPresenterView.getReelsTutorialView().a();
            }
            storylyVerticalFeedPresenterView.setCart(storylyVerticalFeedPresenterView.getReelsDataManager().i());
            storylyVerticalFeedPresenterView.getReelsDataManager().c().a.a().b = new com.appsamurai.storyly.verticalfeed.o(storylyVerticalFeedPresenterView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.appsamurai.storyly.data.managers.ad.c getAdViewManager() {
        return (com.appsamurai.storyly.data.managers.ad.c) this.adViewManager.getValue();
    }

    private final STRCart getCart() {
        return (STRCart) this.cart.getValue(this, u[1]);
    }

    private final com.appsamurai.storyly.data.managers.storage.b getLoadCompletedEventSharedPreferences() {
        return (com.appsamurai.storyly.data.managers.storage.b) this.loadCompletedEventSharedPreferences.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.appsamurai.storyly.localization.a getLocalizationManager() {
        return (com.appsamurai.storyly.localization.a) this.localizationManager.getValue();
    }

    private final com.appsamurai.storyly.data.managers.storage.c getOnScreenEventSharedPreferences() {
        return (com.appsamurai.storyly.data.managers.storage.c) this.onScreenEventSharedPreferences.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.appsamurai.storyly.data.managers.processing.g getReelsDataManager() {
        return (com.appsamurai.storyly.data.managers.processing.g) this.reelsDataManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.appsamurai.storyly.analytics.f getReelsTracker() {
        return (com.appsamurai.storyly.analytics.f) this.reelsTracker.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.appsamurai.storyly.verticalfeed.reelslist.p getReelsTutorialView() {
        return (com.appsamurai.storyly.verticalfeed.reelslist.p) this.reelsTutorialView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.appsamurai.storyly.data.managers.storage.d getSeenStateSharedPreferencesManager() {
        return (com.appsamurai.storyly.data.managers.storage.d) this.seenStateSharedPreferencesManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<i0> getStorylyGroupItems() {
        return (List) this.storylyGroupItems.getValue(this, u[2]);
    }

    private final com.appsamurai.storyly.data.managers.storage.f getTutorialEventSharedPreferences() {
        return (com.appsamurai.storyly.data.managers.storage.f) this.tutorialEventSharedPreferences.getValue();
    }

    private final com.appsamurai.storyly.analytics.c getVisibilityChecker() {
        return (com.appsamurai.storyly.analytics.c) this.visibilityChecker.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCart(STRCart sTRCart) {
        this.cart.setValue(this, u[1], sTRCart);
    }

    private final void setStorylyGroupItems(List<i0> list) {
        this.storylyGroupItems.setValue(this, u[2], list);
    }

    public final void a(final f0 f0Var) {
        final List<i0> listEmptyList = f0Var == null ? null : f0Var.a;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        if (listEmptyList.isEmpty()) {
            IntRange intRangeUntil = RangesKt.until(0, 4);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator<Integer> it = intRangeUntil.iterator();
            while (it.hasNext()) {
                ((IntIterator) it).nextInt();
                arrayList.add(null);
            }
            listEmptyList = arrayList;
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.StorylyVerticalFeedPresenterView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                StorylyVerticalFeedPresenterView.a(this.f$0, f0Var, listEmptyList);
            }
        });
    }

    public final Integer getSelectedStorylyGroupIndex$storyly_release() {
        com.appsamurai.storyly.verticalfeed.group.b bVar = this.f110o;
        if (bVar == null) {
            return null;
        }
        return bVar.getSelectedStorylyGroupIndex();
    }

    public final StorylyVerticalFeedInit getStorylyVerticalFeedInit() {
        return (StorylyVerticalFeedInit) this.storylyVerticalFeedInit.getValue(this, u[0]);
    }

    public final void hydrateProducts(List<STRProductItem> products) {
        Intrinsics.checkNotNullParameter(products, "");
        a(this, com.appsamurai.storyly.data.managers.processing.f.ProductDataUpdate, new c(products, this), null, 4);
    }

    public final void hydrateWishlist(List<STRProductItem> products) {
        Intrinsics.checkNotNullParameter(products, "");
        getReelsDataManager().a(products);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getVisibilityChecker().d();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getVisibilityChecker().e();
        getStorylyGroupRecyclerView().c();
        getAdViewManager().a();
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean hasWindowFocus) {
        super.onWindowFocusChanged(hasWindowFocus);
        getVisibilityChecker().a(hasWindowFocus);
    }

    public final boolean open(final String groupId) {
        Intrinsics.checkNotNullParameter(groupId, "");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.StorylyVerticalFeedPresenterView$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                StorylyVerticalFeedPresenterView.a(this.f$0, groupId);
            }
        });
        return true;
    }

    public final void refresh() {
        a(this, com.appsamurai.storyly.data.managers.processing.f.StorylyData, null, null, 6);
    }

    public final void setSelectedStorylyGroupIndex$storyly_release(Integer num) {
        final com.appsamurai.storyly.verticalfeed.group.b storylyGroupRecyclerView = getStorylyGroupRecyclerView();
        storylyGroupRecyclerView.setSelectedStorylyGroupIndex(num);
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.StorylyVerticalFeedPresenterView$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                StorylyVerticalFeedPresenterView.a(storylyGroupRecyclerView, this);
            }
        }, 150L);
    }

    public final void setStorylyVerticalFeedInit(StorylyVerticalFeedInit storylyVerticalFeedInit) {
        Intrinsics.checkNotNullParameter(storylyVerticalFeedInit, "");
        this.storylyVerticalFeedInit.setValue(this, u[0], storylyVerticalFeedInit);
    }

    public final void updateCart(STRCart cart) {
        Intrinsics.checkNotNullParameter(cart, "");
        getReelsDataManager().a(cart);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void updateStorylyGroupItems$storyly_release(List<i0> groupItems) {
        Intrinsics.checkNotNullParameter(groupItems, "");
        ArrayList arrayList = new ArrayList();
        for (i0 i0Var : groupItems) {
            if (i0Var != null) {
                arrayList.add(i0Var);
            }
        }
        List mutableList = CollectionsKt.toMutableList((Collection) arrayList);
        List<i0> storylyGroupItems = getStorylyGroupItems();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(storylyGroupItems, 10));
        Iterator<T> it = storylyGroupItems.iterator();
        while (it.hasNext()) {
            arrayList2.add(((i0) it.next()).a);
        }
        ArrayList<i0> arrayList3 = new ArrayList();
        for (Object obj : mutableList) {
            if (!arrayList2.contains(((i0) obj).a)) {
                arrayList3.add(obj);
            }
        }
        CollectionsKt.removeAll(mutableList, (Function1) new r(arrayList2));
        ArrayList<Pair> arrayList4 = new ArrayList();
        int i2 = 0;
        for (Object obj2 : mutableList) {
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            i0 i0Var2 = (i0) obj2;
            if (i0Var2.m) {
                arrayList4.add(new Pair(Integer.valueOf(i2), i0Var2));
            }
            i2++;
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj3 : mutableList) {
            if (!((i0) obj3).m) {
                arrayList5.add(obj3);
            }
        }
        List mutableList2 = CollectionsKt.toMutableList((Collection) arrayList5);
        for (i0 i0Var3 : arrayList3) {
            Integer num = i0Var3.f44x;
            if (num == null) {
                mutableList2.add(i0Var3);
            } else {
                int iIntValue = num.intValue();
                if (iIntValue >= mutableList2.size()) {
                    mutableList2.add(i0Var3);
                } else {
                    mutableList2.add(iIntValue, i0Var3);
                }
            }
        }
        for (Pair pair : arrayList4) {
            if (((Number) pair.getFirst()).intValue() >= mutableList2.size()) {
                mutableList2.add(pair.getSecond());
            } else {
                mutableList2.add(((Number) pair.getFirst()).intValue(), pair.getSecond());
            }
        }
        setStorylyGroupItems(mutableList2);
        setSelectedStorylyGroupIndex$storyly_release(0);
    }

    public static final class e extends Lambda implements Function0<Unit> {
        public final void a() {
            final List<STRProductInformation> listJ = StorylyVerticalFeedPresenterView.this.getReelsDataManager().j();
            Handler handler = new Handler(Looper.getMainLooper());
            final StorylyVerticalFeedPresenterView storylyVerticalFeedPresenterView = StorylyVerticalFeedPresenterView.this;
            handler.post(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.StorylyVerticalFeedPresenterView$e$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    StorylyVerticalFeedPresenterView.e.a(storylyVerticalFeedPresenterView, listJ);
                }
            });
        }

        @Override // kotlin.jvm.functions.Function0
        public final /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }

        public static final void a(StorylyVerticalFeedPresenterView storylyVerticalFeedPresenterView, List list) {
            Intrinsics.checkNotNullParameter(storylyVerticalFeedPresenterView, "");
            Intrinsics.checkNotNullParameter(list, "");
            StorylyVerticalFeedPresenterProductListener storylyVerticalFeedProductListener = storylyVerticalFeedPresenterView.getStorylyVerticalFeedProductListener();
            if (storylyVerticalFeedProductListener != null) {
                storylyVerticalFeedProductListener.verticalFeedHydration(storylyVerticalFeedPresenterView, list);
            }
        }

        public e() {
            super(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StorylyVerticalFeedPresenterView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "");
        this.isPaused = true;
        Delegates delegates = Delegates.INSTANCE;
        this.storylyVerticalFeedInit = new m(new StorylyVerticalFeedInit("", null, 2, null), this, context);
        this.seenStateSharedPreferencesManager = LazyKt.lazy(new k(context));
        this.onScreenEventSharedPreferences = LazyKt.lazy(new g(context));
        this.loadCompletedEventSharedPreferences = LazyKt.lazy(new d(context));
        this.adViewManager = LazyKt.lazy(new b());
        this.reelsDataManager = LazyKt.lazy(new h(context, this));
        this.visibilityChecker = LazyKt.lazy(new s(context));
        Delegates delegates2 = Delegates.INSTANCE;
        this.cart = new n(null, this);
        Delegates delegates3 = Delegates.INSTANCE;
        this.storylyGroupItems = new o(new ArrayList(), this);
        this.reelsTutorialView = LazyKt.lazy(new j(context));
        this.tutorialEventSharedPreferences = LazyKt.lazy(new q(context));
        this.reelsTracker = LazyKt.lazy(new i(context, this));
        this.localizationManager = LazyKt.lazy(new f(context));
        com.appsamurai.storyly.util.o.a(context);
        a();
        com.appsamurai.storyly.databinding.u uVarA = com.appsamurai.storyly.databinding.u.a(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(uVarA, "");
        this.binding = uVarA;
        getVisibilityChecker().a(this);
    }

    public static final void access$onVerticalFeedProductEvent(StorylyVerticalFeedPresenterView storylyVerticalFeedPresenterView, StorylyEvent storylyEvent, Function1 function1, Function1 function12, STRCart sTRCart, STRCartItem sTRCartItem) {
        int i2 = a.$EnumSwitchMapping$0[storylyEvent.ordinal()];
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            StorylyVerticalFeedPresenterProductListener storylyVerticalFeedPresenterProductListener = storylyVerticalFeedPresenterView.storylyVerticalFeedProductListener;
            if (storylyVerticalFeedPresenterProductListener != null) {
                storylyVerticalFeedPresenterProductListener.verticalFeedEvent(storylyVerticalFeedPresenterView, com.appsamurai.storyly.analytics.b.a(storylyEvent));
                return;
            }
            return;
        }
        com.appsamurai.storyly.verticalfeed.f fVar = new com.appsamurai.storyly.verticalfeed.f(storylyVerticalFeedPresenterView, function1);
        StorylyVerticalFeedPresenterProductListener storylyVerticalFeedPresenterProductListener2 = storylyVerticalFeedPresenterView.storylyVerticalFeedProductListener;
        if (storylyVerticalFeedPresenterProductListener2 != null) {
            storylyVerticalFeedPresenterProductListener2.verticalFeedUpdateCartEvent(storylyVerticalFeedPresenterView, com.appsamurai.storyly.analytics.b.a(storylyEvent), sTRCart, sTRCartItem, fVar, function12);
        }
    }

    public final void pause() {
        this.isPaused = true;
        com.appsamurai.storyly.verticalfeed.group.b bVar = this.f110o;
        if (bVar != null) {
            bVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.appsamurai.storyly.verticalfeed.group.b getStorylyGroupRecyclerView() {
        com.appsamurai.storyly.verticalfeed.group.b bVar = this.f110o;
        if (bVar != null) {
            return bVar;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        com.appsamurai.storyly.verticalfeed.group.b bVar2 = new com.appsamurai.storyly.verticalfeed.group.b(context, getStorylyVerticalFeedInit().getConfig(), getLocalizationManager());
        this.f110o = bVar2;
        return bVar2;
    }

    public final void play() {
        this.isPaused = false;
        com.appsamurai.storyly.verticalfeed.group.b bVar = this.f110o;
        if ((bVar == null ? null : bVar.getState()) == g.a.Idle) {
            com.appsamurai.storyly.verticalfeed.group.b bVar2 = this.f110o;
            setSelectedStorylyGroupIndex$storyly_release(bVar2 != null ? bVar2.getSelectedStorylyGroupIndex() : null);
        } else {
            com.appsamurai.storyly.verticalfeed.group.b bVar3 = this.f110o;
            if (bVar3 != null) {
                bVar3.d();
            }
        }
    }

    public static final class c extends Lambda implements Function0<Unit> {
        public final /* synthetic */ List<STRProductItem> a;
        public final /* synthetic */ StorylyVerticalFeedPresenterView b;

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
            this.b.getReelsDataManager().a(linkedHashMap);
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(List<STRProductItem> list, StorylyVerticalFeedPresenterView storylyVerticalFeedPresenterView) {
            super(0);
            this.a = list;
            this.b = storylyVerticalFeedPresenterView;
        }
    }

    public static final void a(com.appsamurai.storyly.verticalfeed.group.b bVar, StorylyVerticalFeedPresenterView storylyVerticalFeedPresenterView) {
        com.appsamurai.storyly.verticalfeed.group.g gVarA;
        Intrinsics.checkNotNullParameter(bVar, "");
        Intrinsics.checkNotNullParameter(storylyVerticalFeedPresenterView, "");
        bVar.a();
        if (storylyVerticalFeedPresenterView.getIsPaused() || (gVarA = bVar.a(bVar.getSelectedStorylyGroupIndex())) == null) {
            return;
        }
        gVarA.j();
    }

    public final void a() {
        try {
            EmojiCompat.IsEnabledMessageCompanion().ColorUtils();
        } catch (IllegalStateException unused) {
            EmojiCompat.ColorUtils(new FontRequestEmojiCompatConfig(getContext(), new FontRequest("com.google.android.gms.fonts", "com.google.android.gms", "Noto Color Emoji Compat", R.array.com_google_android_gms_fonts_certs)).ColorUtilsCompanion(true).IsEnabledMessage(new l()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(StorylyVerticalFeedPresenterView storylyVerticalFeedPresenterView, com.appsamurai.storyly.data.managers.processing.f fVar, Function0 function0, Function0 function02, int i2) {
        if ((i2 & 2) != 0) {
            function0 = null;
        }
        if ((i2 & 4) != 0) {
            function02 = null;
        }
        storylyVerticalFeedPresenterView.getReelsDataManager().a(fVar, function0, function02);
    }

    public static final void a(StorylyVerticalFeedPresenterView storylyVerticalFeedPresenterView, f0 f0Var, List list) {
        Intrinsics.checkNotNullParameter(storylyVerticalFeedPresenterView, "");
        Intrinsics.checkNotNullParameter(list, "");
        storylyVerticalFeedPresenterView.getStorylyVerticalFeedInit().getConfig().setStorylyStyle$storyly_release(f0Var == null ? null : f0Var.e);
        storylyVerticalFeedPresenterView.updateStorylyGroupItems$storyly_release(list);
    }

    public static final void a(StorylyVerticalFeedPresenterView storylyVerticalFeedPresenterView, List list, com.appsamurai.storyly.data.managers.network.f fVar) {
        Intrinsics.checkNotNullParameter(storylyVerticalFeedPresenterView, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(fVar, "");
        StorylyVerticalFeedPresenterListener storylyVerticalFeedListener = storylyVerticalFeedPresenterView.getStorylyVerticalFeedListener();
        if (storylyVerticalFeedListener != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(com.appsamurai.storyly.analytics.b.a((StoryGroup) it.next()));
            }
            storylyVerticalFeedListener.verticalFeedLoaded(storylyVerticalFeedPresenterView, arrayList, fVar.a());
        }
    }

    public final void a(List<i0> list, com.appsamurai.storyly.data.managers.processing.f fVar, final com.appsamurai.storyly.data.managers.network.f fVar2, long j2) {
        if (!getOnScreenEventSharedPreferences().b(getStorylyVerticalFeedInit().getStorylyId())) {
            getOnScreenEventSharedPreferences().c(getStorylyVerticalFeedInit().getStorylyId());
            getReelsTracker().b(com.appsamurai.storyly.analytics.a.N, null, null, null, null, (2008 & 32) != 0 ? null : null, null, null, null, null, null);
        }
        if (!getLoadCompletedEventSharedPreferences().a(fVar, getStorylyVerticalFeedInit().getStorylyId())) {
            getLoadCompletedEventSharedPreferences().a(Long.valueOf(j2), fVar, getStorylyVerticalFeedInit().getStorylyId());
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder, "d_s", fVar2.a);
            JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder, "r_t", fVar.name());
            JsonElementBuildersKt.IsEnabledMessage(jsonObjectBuilder, "p_d", Long.valueOf(System.currentTimeMillis() - j2));
            getReelsTracker().b(com.appsamurai.storyly.analytics.a.O, null, null, null, null, (2008 & 32) != 0 ? null : new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), null, null, null, null, null);
        }
        final ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((i0) it.next()).e());
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.StorylyVerticalFeedPresenterView$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                StorylyVerticalFeedPresenterView.a(this.f$0, arrayList, fVar2);
            }
        });
        if ((!getReelsDataManager().j().isEmpty()) && fVar == com.appsamurai.storyly.data.managers.processing.f.StorylyData) {
            a(this, com.appsamurai.storyly.data.managers.processing.f.ProductFallbackUpdate, null, new e(), 2);
        }
    }

    public final boolean a(String str) {
        Object next;
        if (getStorylyGroupItems().isEmpty()) {
            StorylyVerticalFeedPresenterListener storylyVerticalFeedPresenterListener = this.storylyVerticalFeedListener;
            if (storylyVerticalFeedPresenterListener != null) {
                storylyVerticalFeedPresenterListener.verticalFeedShowFailed(this, "Storyly cannot be played due to empty data");
            }
            return false;
        }
        Iterator it = CollectionsKt.withIndex(getStorylyGroupItems()).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((i0) ((IndexedValue) next).getValue()).a, str)) {
                break;
            }
        }
        IndexedValue indexedValue = (IndexedValue) next;
        if (indexedValue != null) {
            final int index = indexedValue.getIndex();
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.StorylyVerticalFeedPresenterView$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    StorylyVerticalFeedPresenterView.a(this.f$0, index);
                }
            }, 150L);
            return true;
        }
        StorylyVerticalFeedPresenterListener storylyVerticalFeedPresenterListener2 = this.storylyVerticalFeedListener;
        if (storylyVerticalFeedPresenterListener2 != null) {
            storylyVerticalFeedPresenterListener2.verticalFeedShowFailed(this, "Vertical feed cannot be played due to invalid/inactive vertical feed group");
        }
        return false;
    }

    public static final void a(StorylyVerticalFeedPresenterView storylyVerticalFeedPresenterView, int i2) {
        Intrinsics.checkNotNullParameter(storylyVerticalFeedPresenterView, "");
        storylyVerticalFeedPresenterView.setSelectedStorylyGroupIndex$storyly_release(Integer.valueOf(i2));
    }

    public static final void a(StorylyVerticalFeedPresenterView storylyVerticalFeedPresenterView, String str) {
        Intrinsics.checkNotNullParameter(storylyVerticalFeedPresenterView, "");
        Intrinsics.checkNotNullParameter(str, "");
        storylyVerticalFeedPresenterView.a(str);
    }

    public final void setStorylyVerticalFeedProductListener(StorylyVerticalFeedPresenterProductListener storylyVerticalFeedPresenterProductListener) {
        this.storylyVerticalFeedProductListener = storylyVerticalFeedPresenterProductListener;
    }

    public final void setStorylyVerticalFeedListener(StorylyVerticalFeedPresenterListener storylyVerticalFeedPresenterListener) {
        this.storylyVerticalFeedListener = storylyVerticalFeedPresenterListener;
    }

    public final void setStorylyVerticalFeedAdViewProvider(StorylyAdViewProvider storylyAdViewProvider) {
        this.storylyVerticalFeedAdViewProvider = storylyAdViewProvider;
    }

    public final void setPaused$storyly_release(boolean z) {
        this.isPaused = z;
    }

    public final void setBinding$storyly_release(com.appsamurai.storyly.databinding.u uVar) {
        Intrinsics.checkNotNullParameter(uVar, "");
        this.binding = uVar;
    }

    public final void setActivity(WeakReference<Activity> weakReference) {
        this.activity = weakReference;
    }

    /* JADX INFO: renamed from: isPaused$storyly_release, reason: from getter */
    public final boolean getIsPaused() {
        return this.isPaused;
    }

    public final StorylyVerticalFeedPresenterProductListener getStorylyVerticalFeedProductListener() {
        return this.storylyVerticalFeedProductListener;
    }

    public final StorylyVerticalFeedPresenterListener getStorylyVerticalFeedListener() {
        return this.storylyVerticalFeedListener;
    }

    public final StorylyAdViewProvider getStorylyVerticalFeedAdViewProvider() {
        return this.storylyVerticalFeedAdViewProvider;
    }

    /* JADX INFO: renamed from: getBinding$storyly_release, reason: from getter */
    public final com.appsamurai.storyly.databinding.u getBinding() {
        return this.binding;
    }

    public final WeakReference<Activity> getActivity() {
        return this.activity;
    }

    public final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StorylyEvent.values().length];
            iArr[StorylyEvent.StoryProductUpdated.ordinal()] = 1;
            iArr[StorylyEvent.StoryProductAdded.ordinal()] = 2;
            iArr[StorylyEvent.StoryProductRemoved.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final class b extends Lambda implements Function0<com.appsamurai.storyly.data.managers.ad.c> {
        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.data.managers.ad.c invoke() {
            return new com.appsamurai.storyly.data.managers.ad.c(new com.appsamurai.storyly.verticalfeed.d(StorylyVerticalFeedPresenterView.this), new com.appsamurai.storyly.verticalfeed.e(StorylyVerticalFeedPresenterView.this));
        }

        public b() {
            super(0);
        }
    }

    public static final class d extends Lambda implements Function0<com.appsamurai.storyly.data.managers.storage.b> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.data.managers.storage.b invoke() {
            return new com.appsamurai.storyly.data.managers.storage.b(this.a, null, 2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class f extends Lambda implements Function0<com.appsamurai.storyly.localization.a> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.localization.a invoke() {
            return new com.appsamurai.storyly.localization.a(this.a);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class g extends Lambda implements Function0<com.appsamurai.storyly.data.managers.storage.c> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.data.managers.storage.c invoke() {
            return new com.appsamurai.storyly.data.managers.storage.c(this.a, null, 2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class h extends Lambda implements Function0<com.appsamurai.storyly.data.managers.processing.g> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ StorylyVerticalFeedPresenterView b;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.data.managers.processing.g invoke() {
            com.appsamurai.storyly.data.managers.processing.g gVar = new com.appsamurai.storyly.data.managers.processing.g(this.a, this.b.getStorylyVerticalFeedInit(), this.b.getReelsTracker());
            StorylyVerticalFeedPresenterView storylyVerticalFeedPresenterView = this.b;
            gVar.i = new com.appsamurai.storyly.verticalfeed.g(storylyVerticalFeedPresenterView);
            gVar.h = new com.appsamurai.storyly.verticalfeed.h(storylyVerticalFeedPresenterView);
            gVar.g = new com.appsamurai.storyly.verticalfeed.i(storylyVerticalFeedPresenterView);
            return gVar;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Context context, StorylyVerticalFeedPresenterView storylyVerticalFeedPresenterView) {
            super(0);
            this.a = context;
            this.b = storylyVerticalFeedPresenterView;
        }
    }

    public static final class i extends Lambda implements Function0<com.appsamurai.storyly.analytics.f> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ StorylyVerticalFeedPresenterView b;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.analytics.f invoke() {
            return new com.appsamurai.storyly.analytics.f(this.a, new com.appsamurai.storyly.verticalfeed.j(this.b), new com.appsamurai.storyly.verticalfeed.k(this.b));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Context context, StorylyVerticalFeedPresenterView storylyVerticalFeedPresenterView) {
            super(0);
            this.a = context;
            this.b = storylyVerticalFeedPresenterView;
        }
    }

    public static final class j extends Lambda implements Function0<com.appsamurai.storyly.verticalfeed.reelslist.p> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.verticalfeed.reelslist.p invoke() {
            return new com.appsamurai.storyly.verticalfeed.reelslist.p(this.a);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class k extends Lambda implements Function0<com.appsamurai.storyly.data.managers.storage.d> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.data.managers.storage.d invoke() {
            return new com.appsamurai.storyly.data.managers.storage.d(this.a, null, 2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class p extends Lambda implements Function1<com.appsamurai.storyly.data.managers.processing.f, Unit> {
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(com.appsamurai.storyly.data.managers.processing.f fVar) {
            com.appsamurai.storyly.data.managers.processing.f fVar2 = fVar;
            Intrinsics.checkNotNullParameter(fVar2, "");
            StorylyVerticalFeedPresenterView.a(StorylyVerticalFeedPresenterView.this, fVar2, null, null, 6);
            return Unit.INSTANCE;
        }

        public p() {
            super(1);
        }
    }

    public static final class q extends Lambda implements Function0<com.appsamurai.storyly.data.managers.storage.f> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.data.managers.storage.f invoke() {
            return new com.appsamurai.storyly.data.managers.storage.f(this.a, "stryly-tutorial-event");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class r extends Lambda implements Function1<i0, Boolean> {
        public final /* synthetic */ List<String> a;

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(i0 i0Var) {
            Intrinsics.checkNotNullParameter(i0Var, "");
            return Boolean.valueOf(!this.a.contains(r2.a));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(List<String> list) {
            super(1);
            this.a = list;
        }
    }

    public static final class s extends Lambda implements Function0<com.appsamurai.storyly.analytics.c> {
        public final /* synthetic */ Context b;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.analytics.c invoke() {
            com.appsamurai.storyly.analytics.c cVar = new com.appsamurai.storyly.analytics.c();
            StorylyVerticalFeedPresenterView storylyVerticalFeedPresenterView = StorylyVerticalFeedPresenterView.this;
            cVar.e = new z(storylyVerticalFeedPresenterView, this.b);
            cVar.f = new a0(storylyVerticalFeedPresenterView);
            return cVar;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(Context context) {
            super(0);
            this.b = context;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StorylyVerticalFeedPresenterView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StorylyVerticalFeedPresenterView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
