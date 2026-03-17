package com.appsamurai.storyly.verticalfeed.listener;

import com.appsamurai.storyly.analytics.VerticalFeedEvent;
import com.appsamurai.storyly.data.managers.product.STRCart;
import com.appsamurai.storyly.data.managers.product.STRCartEventResult;
import com.appsamurai.storyly.data.managers.product.STRCartItem;
import com.appsamurai.storyly.data.managers.product.STRProductInformation;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.data.managers.product.STRWishlistEventResult;
import com.appsamurai.storyly.verticalfeed.StorylyVerticalFeedPresenterView;
import com.google.android.gms.analytics.ecommerce.Promotion;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J%\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\rJa\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0016\u0010\u0013\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00122\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0012H&¢\u0006\u0004\b\u0016\u0010\u0017JW\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u000b\u001a\u00020\n2\u0016\u0010\u0013\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00122\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0012H&¢\u0006\u0004\b\u001b\u0010\u001c"}, d2 = {"Lcom/appsamurai/storyly/verticalfeed/listener/StorylyVerticalFeedPresenterProductListener;", "", "Lcom/appsamurai/storyly/verticalfeed/StorylyVerticalFeedPresenterView;", Promotion.ACTION_VIEW, "", "Lcom/appsamurai/storyly/data/managers/product/STRProductInformation;", "products", "", "verticalFeedHydration", "(Lcom/appsamurai/storyly/verticalfeed/StorylyVerticalFeedPresenterView;Ljava/util/List;)V", "Lcom/appsamurai/storyly/analytics/VerticalFeedEvent;", "event", "verticalFeedEvent", "(Lcom/appsamurai/storyly/verticalfeed/StorylyVerticalFeedPresenterView;Lcom/appsamurai/storyly/analytics/VerticalFeedEvent;)V", "Lcom/appsamurai/storyly/data/managers/product/STRCart;", "cart", "Lcom/appsamurai/storyly/data/managers/product/STRCartItem;", "change", "Lkotlin/Function1;", "onSuccess", "Lcom/appsamurai/storyly/data/managers/product/STRCartEventResult;", "onFail", "verticalFeedUpdateCartEvent", "(Lcom/appsamurai/storyly/verticalfeed/StorylyVerticalFeedPresenterView;Lcom/appsamurai/storyly/analytics/VerticalFeedEvent;Lcom/appsamurai/storyly/data/managers/product/STRCart;Lcom/appsamurai/storyly/data/managers/product/STRCartItem;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/appsamurai/storyly/data/managers/product/STRProductItem;", "item", "Lcom/appsamurai/storyly/data/managers/product/STRWishlistEventResult;", "verticalFeedUpdateWishlistEvent", "(Lcom/appsamurai/storyly/verticalfeed/StorylyVerticalFeedPresenterView;Lcom/appsamurai/storyly/data/managers/product/STRProductItem;Lcom/appsamurai/storyly/analytics/VerticalFeedEvent;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V"}, k = 1, mv = {1, 5, 1})
public interface StorylyVerticalFeedPresenterProductListener {
    void verticalFeedEvent(StorylyVerticalFeedPresenterView view, VerticalFeedEvent event);

    void verticalFeedHydration(StorylyVerticalFeedPresenterView view, List<STRProductInformation> products);

    void verticalFeedUpdateCartEvent(StorylyVerticalFeedPresenterView view, VerticalFeedEvent event, STRCart cart, STRCartItem change, Function1<? super STRCart, Unit> onSuccess, Function1<? super STRCartEventResult, Unit> onFail);

    void verticalFeedUpdateWishlistEvent(StorylyVerticalFeedPresenterView view, STRProductItem item, VerticalFeedEvent event, Function1<? super STRProductItem, Unit> onSuccess, Function1<? super STRWishlistEventResult, Unit> onFail);
}
