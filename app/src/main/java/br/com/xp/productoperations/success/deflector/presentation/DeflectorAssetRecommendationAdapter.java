package br.com.xp.productoperations.success.deflector.presentation;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.productoperations.R;
import br.com.xp.productoperations.databinding.ViewDeflectorAssetRecommendationItemBinding;
import br.com.xp.productoperations.success.deflector.data.model.AssetRecommendationAction;
import br.com.xp.productoperations.success.deflector.data.model.AssetRecommendationButton;
import br.com.xp.productoperations.success.deflector.data.model.AssetRecommendationCard;
import br.com.xp.productoperations.success.deflector.data.model.AssetRecommendationInfo;
import com.xpinc.soma.cards.SomaCardSuggestion;
import com.xpinc.soma.cards.SuggestionInfoItemVO;
import com.xpinc.soma.utils.Style;
import com.xpinc.soma.utils.StyleTextExtensionKt;
import com.xpinc.soma.view.StateComponent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B7\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012 \u0010\n\u001a\u001c\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R.\u0010\u0010\u001a\u001c\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xp/productoperations/success/deflector/presentation/DeflectorAssetRecommendationAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xp/productoperations/success/deflector/presentation/RecommendationViewHolder;", "", "Lbr/com/xp/productoperations/success/deflector/data/model/AssetRecommendationCard;", "p0", "Lkotlin/Function3;", "", "", "", "p1", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function3;)V", "Landroid/view/ViewGroup;", "ColorUtilsCompanion", "(Landroid/view/ViewGroup;)Lbr/com/xp/productoperations/success/deflector/presentation/RecommendationViewHolder;", "IsEnabledMessage", "(Lbr/com/xp/productoperations/success/deflector/presentation/RecommendationViewHolder;I)V", "getItemCount", "()I", "ColorUtils", "Ljava/util/List;", "IsEnabledMessageCompanion", "Lkotlin/jvm/functions/Function3;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DeflectorAssetRecommendationAdapter extends RecyclerView.Adapter<RecommendationViewHolder> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final List<AssetRecommendationCard> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Function3<Integer, String, String, Unit> IsEnabledMessage;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 99;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessage((RecommendationViewHolder) viewHolder, i);
        int i5 = FlutterError + 43;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 10 / 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 33;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        RecommendationViewHolder recommendationViewHolderColorUtilsCompanion = ColorUtilsCompanion(viewGroup);
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = IsEnabledMessage + 73;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 96 / 0;
        }
        return recommendationViewHolderColorUtilsCompanion;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DeflectorAssetRecommendationAdapter(List<AssetRecommendationCard> list, Function3<? super Integer, ? super String, ? super String, Unit> function3) {
        Intrinsics.checkNotNullParameter(list, "");
        this.ColorUtilsCompanion = list;
        this.IsEnabledMessage = function3;
    }

    private static RecommendationViewHolder ColorUtilsCompanion(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        ViewDeflectorAssetRecommendationItemBinding viewDeflectorAssetRecommendationItemBindingFlutterError = ViewDeflectorAssetRecommendationItemBinding.FlutterError(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.IEngagementSignalsCallbackDefault, viewGroup, false));
        Intrinsics.checkNotNullExpressionValue(viewDeflectorAssetRecommendationItemBindingFlutterError, "");
        RecommendationViewHolder recommendationViewHolder = new RecommendationViewHolder(viewDeflectorAssetRecommendationItemBindingFlutterError);
        int i2 = IsEnabledMessage + 13;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return recommendationViewHolder;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0029 A[PHI: r5
      0x0029: PHI (r5v2 kotlin.jvm.functions.Function3<java.lang.Integer, java.lang.String, java.lang.String, kotlin.Unit>) = 
      (r5v1 kotlin.jvm.functions.Function3<java.lang.Integer, java.lang.String, java.lang.String, kotlin.Unit>)
      (r5v4 kotlin.jvm.functions.Function3<java.lang.Integer, java.lang.String, java.lang.String, kotlin.Unit>)
     binds: [B:8:0x0027, B:5:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit IsEnabledMessage(br.com.xp.productoperations.success.deflector.presentation.DeflectorAssetRecommendationAdapter r5, int r6, br.com.xp.productoperations.success.deflector.data.model.AssetRecommendationButton r7) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.success.deflector.presentation.DeflectorAssetRecommendationAdapter.FlutterError
            int r1 = r1 + 77
            int r2 = r1 % 128
            br.com.xp.productoperations.success.deflector.presentation.DeflectorAssetRecommendationAdapter.IsEnabledMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1f
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r2)
            kotlin.jvm.functions.Function3<java.lang.Integer, java.lang.String, java.lang.String, kotlin.Unit> r5 = r5.IsEnabledMessage
            r1 = 44
            int r1 = r1 / 0
            if (r5 == 0) goto L6c
            goto L29
        L1f:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r2)
            kotlin.jvm.functions.Function3<java.lang.Integer, java.lang.String, java.lang.String, kotlin.Unit> r5 = r5.IsEnabledMessage
            if (r5 == 0) goto L6c
        L29:
            java.lang.String r1 = r7.getTitle()
            r3 = 0
            if (r1 != 0) goto L45
            int r1 = br.com.xp.productoperations.success.deflector.presentation.DeflectorAssetRecommendationAdapter.FlutterError
            int r1 = r1 + 95
            int r4 = r1 % 128
            br.com.xp.productoperations.success.deflector.presentation.DeflectorAssetRecommendationAdapter.IsEnabledMessage = r4
            int r1 = r1 % r0
            if (r1 == 0) goto L44
            int r4 = r4 + 9
            int r1 = r4 % 128
            br.com.xp.productoperations.success.deflector.presentation.DeflectorAssetRecommendationAdapter.FlutterError = r1
            int r4 = r4 % r0
            r1 = r2
            goto L45
        L44:
            throw r3
        L45:
            java.util.Locale r4 = java.util.Locale.ROOT
            java.lang.String r1 = r1.toLowerCase(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.String r7 = r7.getAction()
            if (r7 != 0) goto L64
            int r7 = br.com.xp.productoperations.success.deflector.presentation.DeflectorAssetRecommendationAdapter.FlutterError
            int r7 = r7 + 37
            int r4 = r7 % 128
            br.com.xp.productoperations.success.deflector.presentation.DeflectorAssetRecommendationAdapter.IsEnabledMessage = r4
            int r7 = r7 % r0
            if (r7 == 0) goto L60
            goto L65
        L60:
            r3.hashCode()
            throw r3
        L64:
            r2 = r7
        L65:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r5.invoke(r6, r1, r2)
        L6c:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.success.deflector.presentation.DeflectorAssetRecommendationAdapter.IsEnabledMessage(br.com.xp.productoperations.success.deflector.presentation.DeflectorAssetRecommendationAdapter, int, br.com.xp.productoperations.success.deflector.data.model.AssetRecommendationButton):kotlin.Unit");
    }

    private static final Unit ColorUtils(DeflectorAssetRecommendationAdapter deflectorAssetRecommendationAdapter, int i, AssetRecommendationButton assetRecommendationButton) {
        int i2 = 2 % 2;
        String str = "";
        Intrinsics.checkNotNullParameter(deflectorAssetRecommendationAdapter, "");
        Intrinsics.checkNotNullParameter(assetRecommendationButton, "");
        Function3<Integer, String, String, Unit> function3 = deflectorAssetRecommendationAdapter.IsEnabledMessage;
        if (function3 != null) {
            int i3 = IsEnabledMessage + 15;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String title = assetRecommendationButton.getTitle();
            if (title == null) {
                int i5 = IsEnabledMessage + 29;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 13 / 0;
                }
                title = "";
            }
            String lowerCase = title.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "");
            String action = assetRecommendationButton.getAction();
            if (action == null) {
                int i7 = IsEnabledMessage + 95;
                FlutterError = i7 % 128;
                if (i7 % 2 != 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            } else {
                str = action;
            }
            function3.invoke(Integer.valueOf(i), lowerCase, str);
        }
        return Unit.INSTANCE;
    }

    private void IsEnabledMessage(RecommendationViewHolder p0, final int p1) {
        ArrayList arrayListEmptyList;
        final AssetRecommendationButton secondary;
        final AssetRecommendationButton primary;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        SomaCardSuggestion somaCardSuggestion = p0.FlutterError().ColorUtils;
        AssetRecommendationCard assetRecommendationCard = (AssetRecommendationCard) CollectionsKt.getOrNull(this.ColorUtilsCompanion, p1);
        if (assetRecommendationCard != null) {
            int i2 = FlutterError + 33;
            IsEnabledMessage = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                somaCardSuggestion.setTitle(assetRecommendationCard.getTitle());
                somaCardSuggestion.setDescription(assetRecommendationCard.getSubtitle());
                assetRecommendationCard.getInfo();
                obj.hashCode();
                throw null;
            }
            somaCardSuggestion.setTitle(assetRecommendationCard.getTitle());
            somaCardSuggestion.setDescription(assetRecommendationCard.getSubtitle());
            List<AssetRecommendationInfo> info = assetRecommendationCard.getInfo();
            if (info != null) {
                List<AssetRecommendationInfo> list = info;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    int i3 = IsEnabledMessage + 23;
                    FlutterError = i3 % 128;
                    int i4 = i3 % 2;
                    String text = ((AssetRecommendationInfo) it.next()).getText();
                    if (text == null) {
                        text = "";
                    }
                    arrayList.add(new SuggestionInfoItemVO(StyleTextExtensionKt.IsEnabledMessage(text, new Style[0]), false, 2, null));
                }
                arrayListEmptyList = arrayList;
            } else {
                arrayListEmptyList = CollectionsKt.emptyList();
            }
            Intrinsics.checkNotNullParameter(arrayListEmptyList, "");
            somaCardSuggestion.ColorUtilsCompanion = CollectionsKt.toMutableList((Collection) arrayListEmptyList);
            somaCardSuggestion.WakelockPlusApi();
            AssetRecommendationAction actions = assetRecommendationCard.getActions();
            if (actions != null && (primary = actions.getPrimary()) != null) {
                somaCardSuggestion.setPrimaryButtonText(primary.getTitle());
                somaCardSuggestion.setPrimaryButtonListener(new Function0() { // from class: br.com.xp.productoperations.success.deflector.presentation.DeflectorAssetRecommendationAdapter$$ExternalSyntheticLambda0
                    private static int FlutterError = 0;
                    private static int IsEnabledMessage = 1;

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit$r8$lambda$xYuY6px1GU4nJbdESqHgno5veng;
                        int i5 = 2 % 2;
                        int i6 = FlutterError + 31;
                        IsEnabledMessage = i6 % 128;
                        if (i6 % 2 == 0) {
                            unit$r8$lambda$xYuY6px1GU4nJbdESqHgno5veng = DeflectorAssetRecommendationAdapter.$r8$lambda$xYuY6px1GU4nJbdESqHgno5veng(this.ColorUtilsCompanion, p1, primary);
                            int i7 = 54 / 0;
                        } else {
                            unit$r8$lambda$xYuY6px1GU4nJbdESqHgno5veng = DeflectorAssetRecommendationAdapter.$r8$lambda$xYuY6px1GU4nJbdESqHgno5veng(this.ColorUtilsCompanion, p1, primary);
                        }
                        int i8 = FlutterError + 39;
                        IsEnabledMessage = i8 % 128;
                        if (i8 % 2 == 0) {
                            int i9 = 54 / 0;
                        }
                        return unit$r8$lambda$xYuY6px1GU4nJbdESqHgno5veng;
                    }
                });
            }
            AssetRecommendationAction actions2 = assetRecommendationCard.getActions();
            if (actions2 != null && (secondary = actions2.getSecondary()) != null) {
                somaCardSuggestion.setSecondaryButtonText(secondary.getTitle());
                somaCardSuggestion.setSecondaryButtonListener(new Function0() { // from class: br.com.xp.productoperations.success.deflector.presentation.DeflectorAssetRecommendationAdapter$$ExternalSyntheticLambda1
                    private static int ColorUtils = 1;
                    private static int IsEnabledMessage;

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i5 = 2 % 2;
                        int i6 = IsEnabledMessage + 7;
                        ColorUtils = i6 % 128;
                        int i7 = i6 % 2;
                        Unit unit$r8$lambda$raI8BPKO0h9Ss7Wivk6rg2mNdsc = DeflectorAssetRecommendationAdapter.$r8$lambda$raI8BPKO0h9Ss7Wivk6rg2mNdsc(this.ColorUtilsCompanion, p1, secondary);
                        int i8 = ColorUtils + 5;
                        IsEnabledMessage = i8 % 128;
                        if (i8 % 2 == 0) {
                            return unit$r8$lambda$raI8BPKO0h9Ss7Wivk6rg2mNdsc;
                        }
                        Object obj2 = null;
                        obj2.hashCode();
                        throw null;
                    }
                });
            }
            somaCardSuggestion.setFavoriteEnabled(false);
            somaCardSuggestion.setCurrentState(StateComponent.State.ColorUtilsCompanion);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int size = this.ColorUtilsCompanion.size();
        int i4 = IsEnabledMessage + 83;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 3 / 0;
        }
        return size;
    }

    public static /* synthetic */ Unit $r8$lambda$xYuY6px1GU4nJbdESqHgno5veng(DeflectorAssetRecommendationAdapter deflectorAssetRecommendationAdapter, int i, AssetRecommendationButton assetRecommendationButton) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 5;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(deflectorAssetRecommendationAdapter, i, assetRecommendationButton);
        if (i4 == 0) {
            int i5 = 58 / 0;
        }
        int i6 = IsEnabledMessage + 23;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit $r8$lambda$raI8BPKO0h9Ss7Wivk6rg2mNdsc(DeflectorAssetRecommendationAdapter deflectorAssetRecommendationAdapter, int i, AssetRecommendationButton assetRecommendationButton) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 75;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Unit unitColorUtils = ColorUtils(deflectorAssetRecommendationAdapter, i, assetRecommendationButton);
        int i5 = FlutterError + 81;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return unitColorUtils;
    }
}
