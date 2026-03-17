package com.appsamurai.storyly.storyly_flutter;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import com.appsamurai.storyly.Story;
import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.StoryGroup;
import com.appsamurai.storyly.StorylyDataSource;
import com.appsamurai.storyly.StorylyInit;
import com.appsamurai.storyly.StorylyListener;
import com.appsamurai.storyly.StorylyProductListener;
import com.appsamurai.storyly.StorylyView;
import com.appsamurai.storyly.analytics.StorylyEvent;
import com.appsamurai.storyly.data.managers.product.STRCart;
import com.appsamurai.storyly.data.managers.product.STRCartEventResult;
import com.appsamurai.storyly.data.managers.product.STRCartItem;
import com.appsamurai.storyly.data.managers.product.STRProductInformation;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.data.managers.product.STRWishlistEventResult;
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
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002BC\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\"\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tj\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b`\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R0\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tj\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b`\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0016RL\u0010\u001c\u001a8\u0012\u0004\u0012\u00020\n\u0012.\u0012,\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0019\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00190\u00180\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001b\u0010'\u001a\u00020\"8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&RL\u0010*\u001a8\u0012\u0004\u0012\u00020\n\u0012.\u0012,\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010(\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0019\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00190\u00180\u00178\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b*\u0010\u001d"}, d2 = {"Lcom/appsamurai/storyly/storyly_flutter/FlutterStorylyView;", "Lio/flutter/plugin/platform/PlatformView;", "Lcom/appsamurai/storyly/StorylyListener;", "Landroid/content/Context;", "context", "Lio/flutter/plugin/common/BinaryMessenger;", "messenger", "", "viewId", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/IsEnabledMessage;", "args", "<init>", "(Landroid/content/Context;Lio/flutter/plugin/common/BinaryMessenger;ILjava/util/HashMap;)V", "", "dispose", "()V", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Ljava/util/HashMap;", "", "Lkotlin/Pair;", "Lkotlin/Function1;", "Lcom/appsamurai/storyly/data/managers/product/STRCart;", "Lcom/appsamurai/storyly/data/managers/product/STRCartEventResult;", "cartUpdateSuccessFailCallbackMap", "Ljava/util/Map;", "Landroid/content/Context;", "Lio/flutter/plugin/common/MethodChannel;", "methodChannel", "Lio/flutter/plugin/common/MethodChannel;", "Lcom/appsamurai/storyly/StorylyView;", "storylyView$delegate", "Lkotlin/Lazy;", "getStorylyView", "()Lcom/appsamurai/storyly/StorylyView;", "storylyView", "Lcom/appsamurai/storyly/data/managers/product/STRProductItem;", "Lcom/appsamurai/storyly/data/managers/product/STRWishlistEventResult;", "wishlistUpdateSuccessFailCallbackMap"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FlutterStorylyView implements PlatformView, StorylyListener {
    private final HashMap<String, Object> args;
    private Map<String, Pair<Function1<STRCart, Unit>, Function1<STRCartEventResult, Unit>>> cartUpdateSuccessFailCallbackMap;
    private final Context context;
    private final MethodChannel methodChannel;

    /* JADX INFO: renamed from: storylyView$delegate, reason: from kotlin metadata */
    private final Lazy storylyView;
    private Map<String, Pair<Function1<STRProductItem, Unit>, Function1<STRWishlistEventResult, Unit>>> wishlistUpdateSuccessFailCallbackMap;

    @Override // io.flutter.plugin.platform.PlatformView
    public final void dispose() {
    }

    public FlutterStorylyView(Context context, BinaryMessenger binaryMessenger, int i, HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(binaryMessenger, "");
        Intrinsics.checkNotNullParameter(map, "");
        this.context = context;
        this.args = map;
        this.cartUpdateSuccessFailCallbackMap = new LinkedHashMap();
        this.wishlistUpdateSuccessFailCallbackMap = new LinkedHashMap();
        StringBuilder sb = new StringBuilder("com.appsamurai.storyly/flutter_storyly_view_");
        sb.append(i);
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, sb.toString());
        methodChannel.setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: com.appsamurai.storyly.storyly_flutter.FlutterStorylyView$$ExternalSyntheticLambda0
            @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
            public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                FlutterStorylyView.m619methodChannel$lambda17$lambda16(this.f$0, methodCall, result);
            }
        });
        this.methodChannel = methodChannel;
        this.storylyView = LazyKt.lazy(new Function0<StorylyView>() { // from class: com.appsamurai.storyly.storyly_flutter.FlutterStorylyView$storylyView$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final StorylyView invoke() {
                StorylyView storylyView = new StorylyView(this.this$0.context, null, 0, 6, null);
                final FlutterStorylyView flutterStorylyView = this.this$0;
                Context context2 = storylyView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "");
                StorylyInit storylyInit$storyly_flutter_release = new StorylyInitMapper(context2).getStorylyInit$storyly_flutter_release(flutterStorylyView.args);
                if (storylyInit$storyly_flutter_release != null) {
                    storylyView.setStorylyInit(storylyInit$storyly_flutter_release);
                    Object obj = flutterStorylyView.args.get("storylyBackgroundColor");
                    String str = obj instanceof String ? (String) obj : null;
                    if (str != null) {
                        storylyView.setBackgroundColor(Color.parseColor(str));
                    }
                    storylyView.setStorylyProductListener(new StorylyProductListener() { // from class: com.appsamurai.storyly.storyly_flutter.FlutterStorylyView$storylyView$2$1$2
                        @Override // com.appsamurai.storyly.StorylyProductListener
                        public final void storylyEvent(StorylyView storylyView2, StorylyEvent event) {
                            Intrinsics.checkNotNullParameter(storylyView2, "");
                            Intrinsics.checkNotNullParameter(event, "");
                            flutterStorylyView.methodChannel.invokeMethod("storylyProductEvent", MapsKt.mapOf(TuplesKt.to("event", event.name())));
                        }

                        @Override // com.appsamurai.storyly.StorylyProductListener
                        public final void storylyHydration(StorylyView storylyView2, List<STRProductInformation> products) {
                            Intrinsics.checkNotNullParameter(storylyView2, "");
                            Intrinsics.checkNotNullParameter(products, "");
                            MethodChannel methodChannel2 = flutterStorylyView.methodChannel;
                            List<STRProductInformation> list = products;
                            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add(StorylyDataKt.createSTRProductInformationMap((STRProductInformation) it.next()));
                            }
                            methodChannel2.invokeMethod("storylyOnHydration", MapsKt.mapOf(TuplesKt.to("products", arrayList)));
                        }

                        @Override // com.appsamurai.storyly.StorylyProductListener
                        public final void storylyUpdateCartEvent(StorylyView storylyView2, StorylyEvent event, STRCart cart, STRCartItem change, Function1<? super STRCart, Unit> onSuccess, Function1<? super STRCartEventResult, Unit> onFail) {
                            Intrinsics.checkNotNullParameter(storylyView2, "");
                            Intrinsics.checkNotNullParameter(event, "");
                            String string = UUID.randomUUID().toString();
                            Intrinsics.checkNotNullExpressionValue(string, "");
                            flutterStorylyView.cartUpdateSuccessFailCallbackMap.put(string, new Pair(onSuccess, onFail));
                            flutterStorylyView.methodChannel.invokeMethod("storylyOnProductCartUpdated", MapsKt.mapOf(TuplesKt.to("event", event.name()), TuplesKt.to("cart", StorylyDataKt.createSTRCartMap(cart)), TuplesKt.to("change", StorylyDataKt.createSTRCartItemMap(change)), TuplesKt.to("responseId", string)));
                        }

                        @Override // com.appsamurai.storyly.StorylyProductListener
                        public final void storylyUpdateWishlistEvent(StorylyView storylyView2, STRProductItem item, StorylyEvent event, Function1<? super STRProductItem, Unit> onSuccess, Function1<? super STRWishlistEventResult, Unit> onFail) {
                            Intrinsics.checkNotNullParameter(storylyView2, "");
                            Intrinsics.checkNotNullParameter(event, "");
                            String string = UUID.randomUUID().toString();
                            Intrinsics.checkNotNullExpressionValue(string, "");
                            flutterStorylyView.wishlistUpdateSuccessFailCallbackMap.put(string, new Pair(onSuccess, onFail));
                            flutterStorylyView.methodChannel.invokeMethod("storylyOnWishlistUpdated", MapsKt.mapOf(TuplesKt.to("event", event.name()), TuplesKt.to("item", StorylyDataKt.createSTRProductItemMap(item)), TuplesKt.to("responseId", string)));
                        }
                    });
                    storylyView.setStorylyListener(new StorylyListener() { // from class: com.appsamurai.storyly.storyly_flutter.FlutterStorylyView$storylyView$2$1$3
                        @Override // com.appsamurai.storyly.StorylyListener
                        public final void storylyStoryShowFailed(StorylyView storylyView2, String str2) {
                            StorylyListener.DefaultImpls.storylyStoryShowFailed(this, storylyView2, str2);
                        }

                        @Override // com.appsamurai.storyly.StorylyListener
                        public final void storylyActionClicked(StorylyView storylyView2, Story story) {
                            Intrinsics.checkNotNullParameter(storylyView2, "");
                            Intrinsics.checkNotNullParameter(story, "");
                            flutterStorylyView.methodChannel.invokeMethod("storylyActionClicked", StorylyDataKt.createStoryMap(story));
                        }

                        @Override // com.appsamurai.storyly.StorylyListener
                        public final void storylyLoaded(StorylyView storylyView2, List<StoryGroup> storyGroupList, StorylyDataSource dataSource) {
                            Intrinsics.checkNotNullParameter(storylyView2, "");
                            Intrinsics.checkNotNullParameter(storyGroupList, "");
                            Intrinsics.checkNotNullParameter(dataSource, "");
                            MethodChannel methodChannel2 = flutterStorylyView.methodChannel;
                            Pair[] pairArr = new Pair[2];
                            List<StoryGroup> list = storyGroupList;
                            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add(StorylyDataKt.createStoryGroupMap((StoryGroup) it.next()));
                            }
                            pairArr[0] = TuplesKt.to("storyGroups", arrayList);
                            pairArr[1] = TuplesKt.to("dataSource", dataSource.getValue());
                            methodChannel2.invokeMethod("storylyLoaded", MapsKt.mapOf(pairArr));
                        }

                        @Override // com.appsamurai.storyly.StorylyListener
                        public final void storylyLoadFailed(StorylyView storylyView2, String errorMessage) {
                            Intrinsics.checkNotNullParameter(storylyView2, "");
                            Intrinsics.checkNotNullParameter(errorMessage, "");
                            flutterStorylyView.methodChannel.invokeMethod("storylyLoadFailed", errorMessage);
                        }

                        @Override // com.appsamurai.storyly.StorylyListener
                        public final void storylyEvent(StorylyView storylyView2, StorylyEvent event, StoryGroup storyGroup, Story story, StoryComponent storyComponent) {
                            Intrinsics.checkNotNullParameter(storylyView2, "");
                            Intrinsics.checkNotNullParameter(event, "");
                            MethodChannel methodChannel2 = flutterStorylyView.methodChannel;
                            Pair[] pairArr = new Pair[4];
                            pairArr[0] = TuplesKt.to("event", event.name());
                            pairArr[1] = TuplesKt.to("storyGroup", storyGroup != null ? StorylyDataKt.createStoryGroupMap(storyGroup) : null);
                            pairArr[2] = TuplesKt.to("story", story != null ? StorylyDataKt.createStoryMap(story) : null);
                            pairArr[3] = TuplesKt.to("storyComponent", storyComponent != null ? StorylyDataKt.createStoryComponentMap(storyComponent) : null);
                            methodChannel2.invokeMethod("storylyEvent", MapsKt.mapOf(pairArr));
                        }

                        @Override // com.appsamurai.storyly.StorylyListener
                        public final void storylyStoryShown(StorylyView storylyView2) {
                            Intrinsics.checkNotNullParameter(storylyView2, "");
                            flutterStorylyView.methodChannel.invokeMethod("storylyStoryShown", null);
                        }

                        @Override // com.appsamurai.storyly.StorylyListener
                        public final void storylyStoryDismissed(StorylyView storylyView2) {
                            Intrinsics.checkNotNullParameter(storylyView2, "");
                            flutterStorylyView.methodChannel.invokeMethod("storylyStoryDismissed", null);
                        }

                        @Override // com.appsamurai.storyly.StorylyListener
                        public final void storylyUserInteracted(StorylyView storylyView2, StoryGroup storyGroup, Story story, StoryComponent storyComponent) {
                            Intrinsics.checkNotNullParameter(storylyView2, "");
                            Intrinsics.checkNotNullParameter(storyGroup, "");
                            Intrinsics.checkNotNullParameter(story, "");
                            Intrinsics.checkNotNullParameter(storyComponent, "");
                            flutterStorylyView.methodChannel.invokeMethod("storylyUserInteracted", MapsKt.mapOf(TuplesKt.to("storyGroup", StorylyDataKt.createStoryGroupMap(storyGroup)), TuplesKt.to("story", StorylyDataKt.createStoryMap(story)), TuplesKt.to("storyComponent", StorylyDataKt.createStoryComponentMap(storyComponent))));
                        }

                        @Override // com.appsamurai.storyly.StorylyListener
                        public final void storylySizeChanged(StorylyView storylyView2, Pair<Integer, Integer> size) {
                            Intrinsics.checkNotNullParameter(storylyView2, "");
                            Intrinsics.checkNotNullParameter(size, "");
                            flutterStorylyView.methodChannel.invokeMethod("storylySizeChanged", MapsKt.mapOf(TuplesKt.to("width", Float.valueOf(size.getFirst().intValue())), TuplesKt.to("height", Float.valueOf(size.getSecond().intValue()))));
                        }
                    });
                }
                return storylyView;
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
    /* JADX WARN: Removed duplicated region for block: B:164:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02b3  */
    /* JADX INFO: renamed from: methodChannel$lambda-17$lambda-16, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m619methodChannel$lambda17$lambda16(com.appsamurai.storyly.storyly_flutter.FlutterStorylyView r9, io.flutter.plugin.common.MethodCall r10, io.flutter.plugin.common.MethodChannel.Result r11) {
        /*
            Method dump skipped, instruction units count: 778
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.storyly_flutter.FlutterStorylyView.m619methodChannel$lambda17$lambda16(com.appsamurai.storyly.storyly_flutter.FlutterStorylyView, io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }

    private final StorylyView getStorylyView() {
        return (StorylyView) this.storylyView.getValue();
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public final View getView() {
        return getStorylyView();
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
