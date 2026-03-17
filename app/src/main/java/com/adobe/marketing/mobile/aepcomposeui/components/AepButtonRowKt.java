package com.adobe.marketing.mobile.aepcomposeui.components;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.adobe.marketing.mobile.aepcomposeui.style.AepButtonStyle;
import com.adobe.marketing.mobile.aepcomposeui.style.AepRowStyle;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepButton;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aK\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000bH\u0001¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"AepButtonRow", "", MessagingConstants.ContentCard.UIKeys.BUTTONS, "", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepButton;", "buttonsStyle", "", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle;", "rowStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepRowStyle;", "onClick", "Lkotlin/Function1;", "(Ljava/util/List;[Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepRowStyle;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "messaging_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class AepButtonRowKt {
    public static final void AepButtonRow(final List<AepButton> list, final AepButtonStyle[] aepButtonStyleArr, AepRowStyle aepRowStyle, Function1<? super AepButton, Unit> function1, Composer composer, final int i, final int i2) {
        final AepRowStyle aepRowStyle2;
        final int i3;
        Intrinsics.checkNotNullParameter(aepButtonStyleArr, "");
        Composer composerFlutterError = composer.FlutterError(-1005889801);
        if ((i2 & 4) != 0) {
            i3 = i & (-897);
            aepRowStyle2 = new AepRowStyle(null, null, null, 7, null);
        } else {
            aepRowStyle2 = aepRowStyle;
            i3 = i;
        }
        if ((i2 & 8) != 0) {
            function1 = new Function1<AepButton, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepButtonRowKt.AepButtonRow.1
                @Override // kotlin.jvm.functions.Function1
                public final /* bridge */ /* synthetic */ Unit invoke(AepButton aepButton) {
                    invoke2(aepButton);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(AepButton aepButton) {
                    Intrinsics.checkNotNullParameter(aepButton, "");
                }
            };
        }
        final Function1<? super AepButton, Unit> function12 = function1;
        if (list != null) {
            AepRowKt.AepRow(aepRowStyle2, ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, -1565427796, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepButtonRowKt$AepButtonRow$2$1
                @Override // kotlin.jvm.functions.Function3
                public final /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                    invoke(rowScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope rowScope, Composer composer2, int i4) {
                    Intrinsics.checkNotNullParameter(rowScope, "");
                    if ((i4 & 14) == 0) {
                        i4 |= composer2.IsEnabledMessageCompanion(rowScope) ? 4 : 2;
                    }
                    if ((i4 & 91) == 18 && composer2.ICustomTabsServiceDefault()) {
                        composer2.ICustomTabsCallbackStub();
                        return;
                    }
                    List<AepButton> list2 = list;
                    final Function1<AepButton, Unit> function13 = function12;
                    AepButtonStyle[] aepButtonStyleArr2 = aepButtonStyleArr;
                    int i5 = 0;
                    for (Object obj : list2) {
                        if (i5 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        final AepButton aepButton = (AepButton) obj;
                        composer2.IsEnabledMessage(511388516);
                        boolean zIsEnabledMessageCompanion = composer2.IsEnabledMessageCompanion(function13);
                        boolean zIsEnabledMessageCompanion2 = composer2.IsEnabledMessageCompanion(aepButton);
                        Object objICustomTabsCallback_Parcel = composer2.ICustomTabsCallback_Parcel();
                        if ((zIsEnabledMessageCompanion | zIsEnabledMessageCompanion2) || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                            objICustomTabsCallback_Parcel = (Function0) new Function0<Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepButtonRowKt$AepButtonRow$2$1$1$1$1
                                @Override // kotlin.jvm.functions.Function0
                                public final /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    function13.invoke(aepButton);
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(0);
                                }
                            };
                            composer2.FlutterError(objICustomTabsCallback_Parcel);
                        }
                        composer2.Messages_gKt();
                        Function0 function0 = (Function0) objICustomTabsCallback_Parcel;
                        AepButtonStyle aepButtonStyle = aepButtonStyleArr2[i5];
                        Modifier.Companion modifier = aepButtonStyle.getModifier();
                        if (modifier == null) {
                            modifier = Modifier.INSTANCE;
                        }
                        aepButtonStyle.setModifier(modifier.FlutterError(rowScope.IsEnabledMessage(Modifier.INSTANCE, 1.0f, true)));
                        Unit unit = Unit.INSTANCE;
                        AepButtonKt.AepButton(aepButton, function0, aepButtonStyle, composer2, 512, 0);
                        i5++;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(3);
                }
            }), composerFlutterError, 56, 0);
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepButtonRowKt.AepButtonRow.3
                public final void invoke(Composer composer2, int i4) {
                    AepButtonRowKt.AepButtonRow(list, aepButtonStyleArr, aepRowStyle2, function12, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1), i2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }
            });
        }
    }
}
