package com.appsamurai.storyly.storyly_flutter.vertical_feed;

import android.content.Context;
import android.view.View;
import com.appsamurai.storyly.Story;
import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.StoryGroup;
import com.appsamurai.storyly.StorylyDataSource;
import com.appsamurai.storyly.StorylyListener;
import com.appsamurai.storyly.StorylyView;
import com.appsamurai.storyly.analytics.StorylyEvent;
import com.appsamurai.storyly.analytics.VerticalFeedEvent;
import com.appsamurai.storyly.data.managers.product.STRCart;
import com.appsamurai.storyly.data.managers.product.STRCartEventResult;
import com.appsamurai.storyly.data.managers.product.STRCartItem;
import com.appsamurai.storyly.data.managers.product.STRProductInformation;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.data.managers.product.STRWishlistEventResult;
import com.appsamurai.storyly.storyly_flutter.StorylyDataKt;
import com.appsamurai.storyly.verticalfeed.StorylyVerticalFeedBarView;
import com.appsamurai.storyly.verticalfeed.StorylyVerticalFeedInit;
import com.appsamurai.storyly.verticalfeed.VerticalFeedGroup;
import com.appsamurai.storyly.verticalfeed.VerticalFeedItem;
import com.appsamurai.storyly.verticalfeed.VerticalFeedItemComponent;
import com.appsamurai.storyly.verticalfeed.core.STRVerticalFeedView;
import com.appsamurai.storyly.verticalfeed.listener.StorylyVerticalFeedListener;
import com.appsamurai.storyly.verticalfeed.listener.StorylyVerticalFeedProductListener;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.platform.PlatformView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002BC\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\"\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tj\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b`\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R0\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tj\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b`\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0016RL\u0010\u001c\u001a8\u0012\u0004\u0012\u00020\n\u0012.\u0012,\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0019\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00190\u00180\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001b\u0010'\u001a\u00020\"8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&RL\u0010*\u001a8\u0012\u0004\u0012\u00020\n\u0012.\u0012,\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010(\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0019\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00190\u00180\u00178\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b*\u0010\u001d"}, d2 = {"Lcom/appsamurai/storyly/storyly_flutter/vertical_feed/FlutterVerticalFeedBarView;", "Lio/flutter/plugin/platform/PlatformView;", "Lcom/appsamurai/storyly/StorylyListener;", "Landroid/content/Context;", "context", "Lio/flutter/plugin/common/BinaryMessenger;", "messenger", "", "viewId", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/IsEnabledMessage;", "args", "<init>", "(Landroid/content/Context;Lio/flutter/plugin/common/BinaryMessenger;ILjava/util/HashMap;)V", "", "dispose", "()V", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Ljava/util/HashMap;", "", "Lkotlin/Pair;", "Lkotlin/Function1;", "Lcom/appsamurai/storyly/data/managers/product/STRCart;", "Lcom/appsamurai/storyly/data/managers/product/STRCartEventResult;", "cartUpdateSuccessFailCallbackMap", "Ljava/util/Map;", "Landroid/content/Context;", "Lio/flutter/plugin/common/MethodChannel;", "methodChannel", "Lio/flutter/plugin/common/MethodChannel;", "Lcom/appsamurai/storyly/verticalfeed/StorylyVerticalFeedBarView;", "verticalFeedView$delegate", "Lkotlin/Lazy;", "getVerticalFeedView", "()Lcom/appsamurai/storyly/verticalfeed/StorylyVerticalFeedBarView;", "verticalFeedView", "Lcom/appsamurai/storyly/data/managers/product/STRProductItem;", "Lcom/appsamurai/storyly/data/managers/product/STRWishlistEventResult;", "wishlistUpdateSuccessFailCallbackMap"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FlutterVerticalFeedBarView implements PlatformView, StorylyListener {
    private final HashMap<String, Object> args;
    private Map<String, Pair<Function1<STRCart, Unit>, Function1<STRCartEventResult, Unit>>> cartUpdateSuccessFailCallbackMap;
    private final Context context;
    private final MethodChannel methodChannel;

    /* JADX INFO: renamed from: verticalFeedView$delegate, reason: from kotlin metadata */
    private final Lazy verticalFeedView;
    private Map<String, Pair<Function1<STRProductItem, Unit>, Function1<STRWishlistEventResult, Unit>>> wishlistUpdateSuccessFailCallbackMap;

    @Override // io.flutter.plugin.platform.PlatformView
    public final void dispose() {
    }

    public FlutterVerticalFeedBarView(Context context, BinaryMessenger binaryMessenger, int i, HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(binaryMessenger, "");
        Intrinsics.checkNotNullParameter(map, "");
        this.context = context;
        this.args = map;
        this.cartUpdateSuccessFailCallbackMap = new LinkedHashMap();
        this.wishlistUpdateSuccessFailCallbackMap = new LinkedHashMap();
        StringBuilder sb = new StringBuilder("com.appsamurai.storyly/flutter_vertical_feed_bar_");
        sb.append(i);
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, sb.toString());
        methodChannel.setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: com.appsamurai.storyly.storyly_flutter.vertical_feed.FlutterVerticalFeedBarView$$ExternalSyntheticLambda0
            @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
            public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                FlutterVerticalFeedBarView.m621methodChannel$lambda17$lambda16(this.f$0, methodCall, result);
            }
        });
        this.methodChannel = methodChannel;
        this.verticalFeedView = LazyKt.lazy(new Function0<StorylyVerticalFeedBarView>() { // from class: com.appsamurai.storyly.storyly_flutter.vertical_feed.FlutterVerticalFeedBarView$verticalFeedView$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final StorylyVerticalFeedBarView invoke() {
                StorylyVerticalFeedBarView storylyVerticalFeedBarView = new StorylyVerticalFeedBarView(this.this$0.context, null, 0, 6, null);
                final FlutterVerticalFeedBarView flutterVerticalFeedBarView = this.this$0;
                Context context2 = storylyVerticalFeedBarView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "");
                StorylyVerticalFeedInit storylyInit = new VerticalFeedInitMapper(context2).getStorylyInit(flutterVerticalFeedBarView.args);
                if (storylyInit != null) {
                    storylyVerticalFeedBarView.setStorylyVerticalFeedInit(storylyInit);
                    storylyVerticalFeedBarView.setStorylyVerticalFeedProductListener(new StorylyVerticalFeedProductListener() { // from class: com.appsamurai.storyly.storyly_flutter.vertical_feed.FlutterVerticalFeedBarView$verticalFeedView$2$1$1
                        @Override // com.appsamurai.storyly.verticalfeed.listener.StorylyVerticalFeedProductListener
                        public final void verticalFeedEvent(STRVerticalFeedView view, VerticalFeedEvent event) {
                            Intrinsics.checkNotNullParameter(view, "");
                            Intrinsics.checkNotNullParameter(event, "");
                            flutterVerticalFeedBarView.methodChannel.invokeMethod("verticalFeedProductEvent", MapsKt.mapOf(TuplesKt.to("event", event.name())));
                        }

                        @Override // com.appsamurai.storyly.verticalfeed.listener.StorylyVerticalFeedProductListener
                        public final void verticalFeedHydration(STRVerticalFeedView view, List<STRProductInformation> products) {
                            Intrinsics.checkNotNullParameter(view, "");
                            Intrinsics.checkNotNullParameter(products, "");
                            MethodChannel methodChannel2 = flutterVerticalFeedBarView.methodChannel;
                            List<STRProductInformation> list = products;
                            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add(StorylyDataKt.createSTRProductInformationMap((STRProductInformation) it.next()));
                            }
                            methodChannel2.invokeMethod("verticalFeedOnProductHydration", MapsKt.mapOf(TuplesKt.to("products", arrayList)));
                        }

                        @Override // com.appsamurai.storyly.verticalfeed.listener.StorylyVerticalFeedProductListener
                        public final void verticalFeedUpdateCartEvent(STRVerticalFeedView view, VerticalFeedEvent event, STRCart cart, STRCartItem change, Function1<? super STRCart, Unit> onSuccess, Function1<? super STRCartEventResult, Unit> onFail) {
                            Intrinsics.checkNotNullParameter(view, "");
                            Intrinsics.checkNotNullParameter(event, "");
                            String string = UUID.randomUUID().toString();
                            Intrinsics.checkNotNullExpressionValue(string, "");
                            flutterVerticalFeedBarView.cartUpdateSuccessFailCallbackMap.put(string, new Pair(onSuccess, onFail));
                            flutterVerticalFeedBarView.methodChannel.invokeMethod("verticalFeedOnProductCartUpdated", MapsKt.mapOf(TuplesKt.to("event", event.name()), TuplesKt.to("cart", StorylyDataKt.createSTRCartMap(cart)), TuplesKt.to("change", StorylyDataKt.createSTRCartItemMap(change)), TuplesKt.to("responseId", string)));
                        }

                        @Override // com.appsamurai.storyly.verticalfeed.listener.StorylyVerticalFeedProductListener
                        public final void verticalFeedUpdateWishlistEvent(STRVerticalFeedView view, STRProductItem item, VerticalFeedEvent event, Function1<? super STRProductItem, Unit> onSuccess, Function1<? super STRWishlistEventResult, Unit> onFail) {
                            Intrinsics.checkNotNullParameter(view, "");
                            Intrinsics.checkNotNullParameter(event, "");
                            String string = UUID.randomUUID().toString();
                            Intrinsics.checkNotNullExpressionValue(string, "");
                            flutterVerticalFeedBarView.wishlistUpdateSuccessFailCallbackMap.put(string, new Pair(onSuccess, onFail));
                            flutterVerticalFeedBarView.methodChannel.invokeMethod("verticalFeedOnWishlistUpdated", MapsKt.mapOf(TuplesKt.to("event", event.name()), TuplesKt.to("item", StorylyDataKt.createSTRProductItemMap(item)), TuplesKt.to("responseId", string)));
                        }
                    });
                    storylyVerticalFeedBarView.setStorylyVerticalFeedListener(new StorylyVerticalFeedListener() { // from class: com.appsamurai.storyly.storyly_flutter.vertical_feed.FlutterVerticalFeedBarView$verticalFeedView$2$1$2
                        @Override // com.appsamurai.storyly.verticalfeed.listener.StorylyVerticalFeedListener
                        public final void verticalFeedLoaded(STRVerticalFeedView view, List<VerticalFeedGroup> feedGroupList, StorylyDataSource dataSource) {
                            Intrinsics.checkNotNullParameter(view, "");
                            Intrinsics.checkNotNullParameter(feedGroupList, "");
                            Intrinsics.checkNotNullParameter(dataSource, "");
                            MethodChannel methodChannel2 = flutterVerticalFeedBarView.methodChannel;
                            Pair[] pairArr = new Pair[2];
                            List<VerticalFeedGroup> list = feedGroupList;
                            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add(VerticalFeedDataKt.createStoryGroupMap((VerticalFeedGroup) it.next()));
                            }
                            pairArr[0] = TuplesKt.to("feedGroupList", arrayList);
                            pairArr[1] = TuplesKt.to("dataSource", dataSource.getValue());
                            methodChannel2.invokeMethod("verticalFeedLoaded", MapsKt.mapOf(pairArr));
                        }

                        @Override // com.appsamurai.storyly.verticalfeed.listener.StorylyVerticalFeedListener
                        public final void verticalFeedLoadFailed(STRVerticalFeedView view, String errorMessage) {
                            Intrinsics.checkNotNullParameter(view, "");
                            Intrinsics.checkNotNullParameter(errorMessage, "");
                            flutterVerticalFeedBarView.methodChannel.invokeMethod("verticalFeedLoadFailed", errorMessage);
                        }

                        @Override // com.appsamurai.storyly.verticalfeed.listener.StorylyVerticalFeedListener
                        public final void verticalFeedEvent(STRVerticalFeedView view, VerticalFeedEvent event, VerticalFeedGroup feedGroup, VerticalFeedItem feedItem, VerticalFeedItemComponent feedItemComponent) {
                            Intrinsics.checkNotNullParameter(view, "");
                            Intrinsics.checkNotNullParameter(event, "");
                            MethodChannel methodChannel2 = flutterVerticalFeedBarView.methodChannel;
                            Pair[] pairArr = new Pair[4];
                            pairArr[0] = TuplesKt.to("event", event.name());
                            pairArr[1] = TuplesKt.to("feedGroup", feedGroup != null ? VerticalFeedDataKt.createStoryGroupMap(feedGroup) : null);
                            pairArr[2] = TuplesKt.to("feedItem", feedItem != null ? VerticalFeedDataKt.createStoryMap(feedItem) : null);
                            pairArr[3] = TuplesKt.to("feedItemComponent", feedItemComponent != null ? VerticalFeedDataKt.createStoryComponentMap(feedItemComponent) : null);
                            methodChannel2.invokeMethod("verticalFeedEvent", MapsKt.mapOf(pairArr));
                        }

                        @Override // com.appsamurai.storyly.verticalfeed.listener.StorylyVerticalFeedListener
                        public final void verticalFeedShown(STRVerticalFeedView view) {
                            Intrinsics.checkNotNullParameter(view, "");
                            flutterVerticalFeedBarView.methodChannel.invokeMethod("verticalFeedShown", null);
                        }

                        @Override // com.appsamurai.storyly.verticalfeed.listener.StorylyVerticalFeedListener
                        public final void verticalFeedShowFailed(STRVerticalFeedView view, String errorMessage) {
                            Intrinsics.checkNotNullParameter(view, "");
                            Intrinsics.checkNotNullParameter(errorMessage, "");
                            flutterVerticalFeedBarView.methodChannel.invokeMethod("verticalFeedShowFailed", errorMessage);
                        }

                        @Override // com.appsamurai.storyly.verticalfeed.listener.StorylyVerticalFeedListener
                        public final void verticalFeedDismissed(STRVerticalFeedView view) {
                            Intrinsics.checkNotNullParameter(view, "");
                            flutterVerticalFeedBarView.methodChannel.invokeMethod("verticalFeedDismissed", null);
                        }

                        @Override // com.appsamurai.storyly.verticalfeed.listener.StorylyVerticalFeedListener
                        public final void verticalFeedActionClicked(STRVerticalFeedView view, VerticalFeedItem feedItem) {
                            Intrinsics.checkNotNullParameter(view, "");
                            Intrinsics.checkNotNullParameter(feedItem, "");
                            flutterVerticalFeedBarView.methodChannel.invokeMethod("verticalFeedActionClicked", VerticalFeedDataKt.createStoryMap(feedItem));
                        }

                        @Override // com.appsamurai.storyly.verticalfeed.listener.StorylyVerticalFeedListener
                        public final void verticalFeedUserInteracted(STRVerticalFeedView view, VerticalFeedGroup feedGroup, VerticalFeedItem feedItem, VerticalFeedItemComponent feedItemComponent) {
                            Intrinsics.checkNotNullParameter(view, "");
                            Intrinsics.checkNotNullParameter(feedGroup, "");
                            Intrinsics.checkNotNullParameter(feedItem, "");
                            Intrinsics.checkNotNullParameter(feedItemComponent, "");
                            flutterVerticalFeedBarView.methodChannel.invokeMethod("verticalFeedUserInteracted", MapsKt.mapOf(TuplesKt.to("feedGroup", VerticalFeedDataKt.createStoryGroupMap(feedGroup)), TuplesKt.to("feedItem", VerticalFeedDataKt.createStoryMap(feedItem)), TuplesKt.to("feedItemComponent", VerticalFeedDataKt.createStoryComponentMap(feedItemComponent))));
                        }
                    });
                }
                return storylyVerticalFeedBarView;
            }

            {
                super(0);
            }
        });
    }

    @Override // com.appsamurai.storyly.StorylyListener
    public final void storylyActionClicked(StorylyView storylyView, Story story) {
        StorylyListener.DefaultImpls.storylyActionClicked(this, storylyView, story);
    }

    @Override // com.appsamurai.storyly.StorylyListener
    public final void storylyEvent(StorylyView storylyView, StorylyEvent storylyEvent, StoryGroup storyGroup, Story story, StoryComponent storyComponent) {
        StorylyListener.DefaultImpls.storylyEvent(this, storylyView, storylyEvent, storyGroup, story, storyComponent);
    }

    @Override // com.appsamurai.storyly.StorylyListener
    public final void storylyLoadFailed(StorylyView storylyView, String str) {
        StorylyListener.DefaultImpls.storylyLoadFailed(this, storylyView, str);
    }

    @Override // com.appsamurai.storyly.StorylyListener
    public final void storylyLoaded(StorylyView storylyView, List<StoryGroup> list, StorylyDataSource storylyDataSource) {
        StorylyListener.DefaultImpls.storylyLoaded(this, storylyView, list, storylyDataSource);
    }

    @Override // com.appsamurai.storyly.StorylyListener
    public final void storylySizeChanged(StorylyView storylyView, Pair<Integer, Integer> pair) {
        StorylyListener.DefaultImpls.storylySizeChanged(this, storylyView, pair);
    }

    @Override // com.appsamurai.storyly.StorylyListener
    public final void storylyStoryDismissed(StorylyView storylyView) {
        StorylyListener.DefaultImpls.storylyStoryDismissed(this, storylyView);
    }

    @Override // com.appsamurai.storyly.StorylyListener
    public final void storylyStoryShowFailed(StorylyView storylyView, String str) {
        StorylyListener.DefaultImpls.storylyStoryShowFailed(this, storylyView, str);
    }

    @Override // com.appsamurai.storyly.StorylyListener
    public final void storylyStoryShown(StorylyView storylyView) {
        StorylyListener.DefaultImpls.storylyStoryShown(this, storylyView);
    }

    @Override // com.appsamurai.storyly.StorylyListener
    public final void storylyUserInteracted(StorylyView storylyView, StoryGroup storyGroup, Story story, StoryComponent storyComponent) {
        StorylyListener.DefaultImpls.storylyUserInteracted(this, storylyView, storyGroup, story, storyComponent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:164:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02ba  */
    /* JADX INFO: renamed from: methodChannel$lambda-17$lambda-16, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m621methodChannel$lambda17$lambda16(com.appsamurai.storyly.storyly_flutter.vertical_feed.FlutterVerticalFeedBarView r9, io.flutter.plugin.common.MethodCall r10, io.flutter.plugin.common.MethodChannel.Result r11) {
        /*
            Method dump skipped, instruction units count: 786
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.storyly_flutter.vertical_feed.FlutterVerticalFeedBarView.m621methodChannel$lambda17$lambda16(com.appsamurai.storyly.storyly_flutter.vertical_feed.FlutterVerticalFeedBarView, io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }

    private final StorylyVerticalFeedBarView getVerticalFeedView() {
        return (StorylyVerticalFeedBarView) this.verticalFeedView.getValue();
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public final View getView() {
        return getVerticalFeedView();
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public final /* synthetic */ void onInputConnectionUnlocked() {
        PlatformView.CC.$default$onInputConnectionUnlocked(this);
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public final /* synthetic */ void onInputConnectionLocked() {
        PlatformView.CC.$default$onInputConnectionLocked(this);
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public final /* synthetic */ void onFlutterViewDetached() {
        PlatformView.CC.$default$onFlutterViewDetached(this);
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public final /* synthetic */ void onFlutterViewAttached(View view) {
        PlatformView.CC.$default$onFlutterViewAttached(this, view);
    }
}
