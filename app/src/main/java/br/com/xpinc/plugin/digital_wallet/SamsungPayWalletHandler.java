package br.com.xpinc.plugin.digital_wallet;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import br.com.xpinc.plugin.digital_wallet.model.CardNetwork;
import br.com.xpinc.plugin.digital_wallet.model.WalletEnum;
import br.com.xpinc.plugin.digital_wallet.model.WalletException;
import br.com.xpinc.plugin.digital_wallet.model.WalletPushPayload;
import br.com.xpinc.plugin.digital_wallet.model.WalletSdkInfo;
import br.com.xpinc.plugin.digital_wallet.model.WalletSdkState;
import com.google.gson.Gson;
import com.samsung.android.sdk.samsungpay.v2.PartnerInfo;
import com.samsung.android.sdk.samsungpay.v2.SamsungPay;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import com.samsung.android.sdk.samsungpay.v2.StatusListener;
import com.samsung.android.sdk.samsungpay.v2.card.AddCardInfo;
import com.samsung.android.sdk.samsungpay.v2.card.AddCardListener;
import com.samsung.android.sdk.samsungpay.v2.card.Card;
import com.samsung.android.sdk.samsungpay.v2.card.CardManager;
import com.samsung.android.sdk.samsungpay.v2.card.GetCardListener;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.ktor.client.request.BuildersJvmKt$receive$$inlined$receive$2;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 42\u00020\u0001:\u00014B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\fJ!\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\fJ\u0017\u0010\u0016\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0016\u0010\u0019J+\u0010\u000b\u001a\f\u0012\b\u0012\u0006*\u00020\u00130\u00130\u001a2\u0006\u0010\u0003\u001a\u00020\u00132\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u000f\u001a\f\u0012\b\u0012\u0006*\u00020\u00130\u00130\u001a2\u0006\u0010\u0003\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u000f\u0010\u001eJ\u001d\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0010J\u0019\u0010\u001f\u001a\f\u0012\b\u0012\u0006*\u00020\u00130\u00130\u001aH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\u000f\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\"J\r\u0010#\u001a\u00020\n¢\u0006\u0004\b#\u0010\fJ\r\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\fR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010$R\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010%R\u0016\u0010\u0016\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010'R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010(R\u0018\u0010#\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010*R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010,\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u00100R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103"}, d2 = {"Lbr/com/xpinc/plugin/digital_wallet/SamsungPayWalletHandler;", "", "Landroid/content/Context;", "p0", "Landroid/app/Activity;", "p1", "", "p2", "<init>", "(Landroid/content/Context;Landroid/app/Activity;Ljava/lang/String;)V", "", "ColorUtils", "()V", "Lio/flutter/plugin/common/MethodCall;", "Lio/flutter/plugin/common/MethodChannel$Result;", "ColorUtilsCompanion", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "", "Landroid/os/Bundle;", "Lbr/com/xpinc/plugin/digital_wallet/model/WalletSdkInfo;", "IsEnabledMessageCompanion", "(ILandroid/os/Bundle;)Lbr/com/xpinc/plugin/digital_wallet/model/WalletSdkInfo;", "FlutterError", "Lbr/com/xpinc/plugin/digital_wallet/model/WalletPushPayload;", "Lcom/samsung/android/sdk/samsungpay/v2/card/AddCardInfo;", "(Lbr/com/xpinc/plugin/digital_wallet/model/WalletPushPayload;)Lcom/samsung/android/sdk/samsungpay/v2/card/AddCardInfo;", "Lio/reactivex/Single;", "(Lbr/com/xpinc/plugin/digital_wallet/model/WalletSdkInfo;Ljava/lang/String;)Lio/reactivex/Single;", "Messages_gKt", "()Ljava/lang/String;", "(Lbr/com/xpinc/plugin/digital_wallet/model/WalletSdkInfo;)Lio/reactivex/Single;", "ToggleMessageCompanion", "()Lio/reactivex/Single;", "", "(Ljava/lang/Throwable;Lio/flutter/plugin/common/MethodChannel$Result;)Lbr/com/xpinc/plugin/digital_wallet/model/WalletSdkInfo;", "IsEnabledMessage", "Landroid/app/Activity;", "Ljava/lang/String;", "Lcom/samsung/android/sdk/samsungpay/v2/card/CardManager;", "Lcom/samsung/android/sdk/samsungpay/v2/card/CardManager;", "Landroid/content/Context;", "Lio/reactivex/disposables/Disposable;", "Lio/reactivex/disposables/Disposable;", "Lcom/google/gson/Gson;", "WakelockPlusApiCompanion", "Lcom/google/gson/Gson;", "WakelockPlusApi", "Lcom/samsung/android/sdk/samsungpay/v2/PartnerInfo;", "Lcom/samsung/android/sdk/samsungpay/v2/PartnerInfo;", "Lcom/samsung/android/sdk/samsungpay/v2/SamsungPay;", "ToggleMessage", "Lcom/samsung/android/sdk/samsungpay/v2/SamsungPay;", "Companion"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SamsungPayWalletHandler {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private CardManager FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Disposable IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Context IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Activity ColorUtils;
    private SamsungPay ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private PartnerInfo WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Gson WakelockPlusApi;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~(i7 | i4);
        int i9 = (~(i5 | i6)) | i8;
        int i10 = (~(i6 | (~i4))) | (~((~i5) | i7)) | i8;
        int i11 = i7 | i5 | i4;
        int i12 = i5 + i4 + i2 + (1050315579 * i3) + (2086215248 * i);
        int i13 = i12 * i12;
        int i14 = (i5 * (-1156115713)) + 1671168000 + ((-1156115713) * i4) + ((-1856302338) * i9) + (i10 * 1856302338) + (1856302338 * i11) + (700186624 * i2) + ((-1303117824) * i3) + (314572800 * i) + (431423488 * i13);
        int i15 = ((i5 * (-961373039)) - 1316831794) + (i4 * (-961373039)) + (i9 * (-990)) + (i10 * 990) + (i11 * 990) + (i2 * (-961372049)) + (i3 * 755842709) + (i * (-1858722640)) + (i13 * (-2040987648));
        int i16 = i14 + (i15 * i15 * 1361641472);
        return i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? i16 != 5 ? ColorUtils(objArr) : ToggleMessageCompanion(objArr) : ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr) : FlutterError(objArr);
    }

    public SamsungPayWalletHandler(Context context, Activity activity, String str) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(activity, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessageCompanion = context;
        this.ColorUtils = activity;
        this.ColorUtilsCompanion = str;
        this.WakelockPlusApi = new Gson();
        String strMessages_gKt = Messages_gKt();
        Bundle bundle = new Bundle();
        bundle.putString(SpaySdk.PARTNER_SERVICE_TYPE, SpaySdk.ServiceType.APP2APP.toString());
        this.WakelockPlusApiCompanion = new PartnerInfo(strMessages_gKt, bundle);
        this.ToggleMessage = new SamsungPay(context, this.WakelockPlusApiCompanion);
        this.FlutterError = new CardManager(context, this.WakelockPlusApiCompanion);
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        SamsungPayWalletHandler samsungPayWalletHandler = (SamsungPayWalletHandler) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 7;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strMessages_gKt = samsungPayWalletHandler.Messages_gKt();
        if (i3 == 0) {
            int i4 = 94 / 0;
        }
        return strMessages_gKt;
    }

    public static final /* synthetic */ WalletSdkInfo ColorUtilsCompanion(SamsungPayWalletHandler samsungPayWalletHandler, int i, Bundle bundle) {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 125;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        WalletSdkInfo walletSdkInfoIsEnabledMessageCompanion = samsungPayWalletHandler.IsEnabledMessageCompanion(i, bundle);
        if (i4 != 0) {
            int i5 = 19 / 0;
        }
        int i6 = Messages_gKt + 17;
        ToggleMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return walletSdkInfoIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final String Messages_gKt() {
        String str;
        int i = 2 % 2;
        String str2 = this.ColorUtilsCompanion;
        Object obj = null;
        switch (str2.hashCode()) {
            case -1711722451:
                return !str2.equals("montebravo") ? "c49d484108ea465cbf66e8" : "4c04567b731948d59c951f";
            case -1479514110:
                return !str2.equals("xpempresas") ? "c49d484108ea465cbf66e8" : "87f98fce040e4140b0a34b";
            case -1402033540:
                if (str2.equals("azimut")) {
                    return "5eac4c8b9ee04fe3acf043";
                }
                int i2 = ToggleMessageCompanion + 83;
                Messages_gKt = i2 % 128;
                if (i2 % 2 == 0) {
                    return "c49d484108ea465cbf66e8";
                }
                obj.hashCode();
                throw null;
            case 3832:
                str = "xp";
                break;
            case 117686:
                if (str2.equals("whg")) {
                    return "7e69164476cc4a5bbda534";
                }
                int i3 = ToggleMessageCompanion + 19;
                Messages_gKt = i3 % 128;
                if (i3 % 2 == 0) {
                    return "c49d484108ea465cbf66e8";
                }
                obj.hashCode();
                throw null;
            case 3500259:
                str = "rico";
                break;
            case 94746189:
                if (str2.equals("clear")) {
                    return "29f05373be274242bb59d9";
                }
                int i4 = ToggleMessageCompanion + 103;
                Messages_gKt = i4 % 128;
                if (i4 % 2 == 0) {
                    return "c49d484108ea465cbf66e8";
                }
                obj.hashCode();
                throw null;
            default:
                return "c49d484108ea465cbf66e8";
        }
        str2.equals(str);
        return "c49d484108ea465cbf66e8";
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        SamsungPayWalletHandler samsungPayWalletHandler = (SamsungPayWalletHandler) objArr[0];
        MethodCall methodCall = (MethodCall) objArr[1];
        final MethodChannel.Result result = (MethodChannel.Result) objArr[2];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(methodCall, "");
        Intrinsics.checkNotNullParameter(result, "");
        WalletPushPayload walletPushPayload = (WalletPushPayload) samsungPayWalletHandler.WakelockPlusApi.fromJson((String) methodCall.argument("walletPushPayloadJson"), WalletPushPayload.class);
        Intrinsics.checkNotNullExpressionValue(walletPushPayload, "");
        samsungPayWalletHandler.FlutterError.addCard(FlutterError(walletPushPayload), new AddCardListener() { // from class: br.com.xpinc.plugin.digital_wallet.SamsungPayWalletHandler$addCard$1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // com.samsung.android.sdk.samsungpay.v2.card.AddCardListener
            public final void onSuccess(int p0, Card p1) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 21;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                result.success(Boolean.TRUE);
                int i5 = ColorUtilsCompanion + 17;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.card.AddCardListener
            public final void onFail(int p0, Bundle p1) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 11;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    result.success(Boolean.FALSE);
                    int i4 = 10 / 0;
                } else {
                    result.success(Boolean.FALSE);
                }
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.card.AddCardListener
            public final void onProgress(int p0, int p1, Bundle p2) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 95;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 59 / 0;
                }
            }
        });
        int i2 = ToggleMessageCompanion + 43;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    private static AddCardInfo FlutterError(WalletPushPayload p0) {
        String str;
        int i = 2 % 2;
        Bundle bundle = new Bundle();
        bundle.putString(AddCardInfo.EXTRA_PROVISION_PAYLOAD, p0.getPayload());
        int i2 = WhenMappings.$EnumSwitchMapping$0[p0.getCardNetwork().ordinal()];
        if (i2 != 1) {
            int i3 = ToggleMessageCompanion + 85;
            Messages_gKt = i3 % 128;
            if (i3 % 2 == 0 ? i2 == 2 : i2 == 5) {
                str = AddCardInfo.PROVIDER_MASTERCARD;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            int i4 = Messages_gKt + 7;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            str = AddCardInfo.PROVIDER_VISA;
        }
        return new AddCardInfo(Card.CARD_TYPE_CREDIT, str, bundle);
    }

    private static final SingleSource IsEnabledMessageCompanion(SamsungPayWalletHandler samsungPayWalletHandler, String str, WalletSdkInfo walletSdkInfo) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 5;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(samsungPayWalletHandler, "");
        Intrinsics.checkNotNullParameter(walletSdkInfo, "");
        Single<WalletSdkInfo> singleColorUtils = samsungPayWalletHandler.ColorUtils(walletSdkInfo, str);
        int i4 = Messages_gKt + 65;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleColorUtils;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SamsungPayWalletHandler samsungPayWalletHandler = (SamsungPayWalletHandler) objArr[0];
        WalletSdkInfo walletSdkInfo = (WalletSdkInfo) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 109;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(samsungPayWalletHandler, "");
        Intrinsics.checkNotNullParameter(walletSdkInfo, "");
        Single single = (Single) IsEnabledMessageCompanion(BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), new Object[]{samsungPayWalletHandler, walletSdkInfo}, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), -453065716, 453065720, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage());
        int i4 = ToggleMessageCompanion + 115;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return single;
    }

    private static final void FlutterError(SamsungPayWalletHandler samsungPayWalletHandler, MethodChannel.Result result, WalletSdkInfo walletSdkInfo) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 117;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(samsungPayWalletHandler, "");
        Intrinsics.checkNotNullParameter(result, "");
        result.success(samsungPayWalletHandler.WakelockPlusApi.toJson(walletSdkInfo));
        int i4 = ToggleMessageCompanion + 117;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 68 / 0;
        }
    }

    private static final WalletSdkInfo FlutterError(SamsungPayWalletHandler samsungPayWalletHandler, MethodChannel.Result result, Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 101;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(samsungPayWalletHandler, "");
        Intrinsics.checkNotNullParameter(result, "");
        Intrinsics.checkNotNullParameter(th, "");
        WalletSdkInfo walletSdkInfoColorUtilsCompanion = samsungPayWalletHandler.ColorUtilsCompanion(th, result);
        int i4 = Messages_gKt + 3;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return walletSdkInfoColorUtilsCompanion;
    }

    public final void IsEnabledMessageCompanion(MethodCall p0, final MethodChannel.Result p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        final String str = (String) p0.argument("lastFourDigitsCard");
        this.IsEnabledMessage = ((Single) IsEnabledMessageCompanion(BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), new Object[]{this}, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), 745417363, -745417362, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage())).flatMap(new Function() { // from class: br.com.xpinc.plugin.digital_wallet.SamsungPayWalletHandler$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 111;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                SamsungPayWalletHandler samsungPayWalletHandler = this.IsEnabledMessage;
                if (i4 == 0) {
                    return SamsungPayWalletHandler.IsEnabledMessage(samsungPayWalletHandler, str, (WalletSdkInfo) obj);
                }
                SamsungPayWalletHandler.IsEnabledMessage(samsungPayWalletHandler, str, (WalletSdkInfo) obj);
                throw null;
            }
        }).flatMap(new Function() { // from class: br.com.xpinc.plugin.digital_wallet.SamsungPayWalletHandler$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 103;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceColorUtilsCompanion = SamsungPayWalletHandler.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (WalletSdkInfo) obj);
                int i5 = ColorUtils + 21;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return singleSourceColorUtilsCompanion;
                }
                throw null;
            }
        }).doOnSuccess(new Consumer() { // from class: br.com.xpinc.plugin.digital_wallet.SamsungPayWalletHandler$$ExternalSyntheticLambda5
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 41;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    SamsungPayWalletHandler.ColorUtils(this.ColorUtils, p1, (WalletSdkInfo) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                SamsungPayWalletHandler.ColorUtils(this.ColorUtils, p1, (WalletSdkInfo) obj);
                int i4 = FlutterError + 65;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }
        }).onErrorReturn(new Function() { // from class: br.com.xpinc.plugin.digital_wallet.SamsungPayWalletHandler$$ExternalSyntheticLambda6
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 1;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                WalletSdkInfo walletSdkInfoColorUtils = SamsungPayWalletHandler.ColorUtils(this.IsEnabledMessageCompanion, p1, (Throwable) obj);
                int i5 = IsEnabledMessage + 81;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return walletSdkInfoColorUtils;
            }
        }).subscribe();
        int i2 = ToggleMessageCompanion + 75;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private final WalletSdkInfo ColorUtilsCompanion(Throwable p0, MethodChannel.Result p1) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 97;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        if (i2 % 2 != 0) {
            if (!(p0 instanceof WalletException)) {
                WalletSdkInfo walletSdkInfo = new WalletSdkInfo(null, null, null, null, null, WalletEnum.SAMSUNG_PAY.getValue(), WalletSdkState.NOT_SUPPORTED, false, Messages_gKt(), 159, null);
                p1.success(this.WakelockPlusApi.toJson(walletSdkInfo));
                return walletSdkInfo;
            }
            int i4 = i3 + 59;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            WalletException walletException = (WalletException) p0;
            p1.success(this.WakelockPlusApi.toJson(walletException.getWalletSdkInfo()));
            return walletException.getWalletSdkInfo();
        }
        boolean z = p0 instanceof WalletException;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        final SamsungPayWalletHandler samsungPayWalletHandler = (SamsungPayWalletHandler) objArr[0];
        int i = 2 % 2;
        Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: br.com.xpinc.plugin.digital_wallet.SamsungPayWalletHandler$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter singleEmitter) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 35;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                SamsungPayWalletHandler.IsEnabledMessageCompanion(this.FlutterError, singleEmitter);
                if (i4 == 0) {
                    int i5 = 62 / 0;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "");
        int i2 = Messages_gKt + 5;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return singleCreate;
    }

    private static final void IsEnabledMessage(final SamsungPayWalletHandler samsungPayWalletHandler, final SingleEmitter singleEmitter) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(samsungPayWalletHandler, "");
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        samsungPayWalletHandler.ToggleMessage.getSamsungPayStatus(new StatusListener() { // from class: br.com.xpinc.plugin.digital_wallet.SamsungPayWalletHandler$getWalletStatus$1$1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // com.samsung.android.sdk.samsungpay.v2.StatusListener
            public final void onSuccess(int p0, Bundle p1) {
                int i2 = 2 % 2;
                WalletSdkInfo walletSdkInfoColorUtilsCompanion = SamsungPayWalletHandler.ColorUtilsCompanion(this.ColorUtilsCompanion, p0, p1);
                if (singleEmitter.isDisposed()) {
                    return;
                }
                if (walletSdkInfoColorUtilsCompanion.getState() != WalletSdkState.READY) {
                    singleEmitter.onError(new WalletException(walletSdkInfoColorUtilsCompanion));
                    return;
                }
                int i3 = ColorUtils + 41;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                singleEmitter.onSuccess(walletSdkInfoColorUtilsCompanion);
                int i5 = IsEnabledMessage + 3;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 46 / 0;
                }
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.StatusListener
            public final void onFail(int p0, Bundle p1) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 85;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    singleEmitter.isDisposed();
                    throw null;
                }
                if (!singleEmitter.isDisposed()) {
                    SingleEmitter<WalletSdkInfo> singleEmitter2 = singleEmitter;
                    WalletSdkState walletSdkState = WalletSdkState.NOT_SUPPORTED;
                    singleEmitter2.onError(new WalletException(new WalletSdkInfo(null, null, null, null, null, WalletEnum.SAMSUNG_PAY.getValue(), walletSdkState, false, (String) SamsungPayWalletHandler.IsEnabledMessageCompanion(BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), new Object[]{this.ColorUtilsCompanion}, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), -1792102390, 1792102390, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage()), 159, null)));
                }
                int i4 = ColorUtils + 91;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        int i2 = ToggleMessageCompanion + 85;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final br.com.xpinc.plugin.digital_wallet.model.WalletSdkInfo IsEnabledMessageCompanion(int r29, android.os.Bundle r30) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.plugin.digital_wallet.SamsungPayWalletHandler.IsEnabledMessageCompanion(int, android.os.Bundle):br.com.xpinc.plugin.digital_wallet.model.WalletSdkInfo");
    }

    private final Single<WalletSdkInfo> ColorUtils(final WalletSdkInfo p0, final String p1) {
        int i = 2 % 2;
        Single<WalletSdkInfo> singleCreate = Single.create(new SingleOnSubscribe() { // from class: br.com.xpinc.plugin.digital_wallet.SamsungPayWalletHandler$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter singleEmitter) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 5;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SamsungPayWalletHandler samsungPayWalletHandler = this.FlutterError;
                if (i4 == 0) {
                    SamsungPayWalletHandler.IsEnabledMessage(samsungPayWalletHandler, p0, p1, singleEmitter);
                } else {
                    SamsungPayWalletHandler.IsEnabledMessage(samsungPayWalletHandler, p0, p1, singleEmitter);
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "");
        int i2 = ToggleMessageCompanion + 87;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return singleCreate;
        }
        throw null;
    }

    private static final void IsEnabledMessageCompanion(final SamsungPayWalletHandler samsungPayWalletHandler, final WalletSdkInfo walletSdkInfo, final String str, final SingleEmitter singleEmitter) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(samsungPayWalletHandler, "");
        Intrinsics.checkNotNullParameter(walletSdkInfo, "");
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        samsungPayWalletHandler.FlutterError.getAllCards(new Bundle(), new GetCardListener() { // from class: br.com.xpinc.plugin.digital_wallet.SamsungPayWalletHandler$getCardAvailabilityStatus$1$1
            private static int ColorUtilsCompanion = 0;
            private static int WakelockPlusApi = 1;

            @Override // com.samsung.android.sdk.samsungpay.v2.card.GetCardListener
            public final void onSuccess(List<Card> p0) {
                Card card;
                Object next;
                int i2 = 2 % 2;
                String cardStatus = null;
                if (p0 != null) {
                    String str2 = str;
                    Iterator<T> it = p0.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        if (Intrinsics.areEqual(str2, ((Card) next).getCardInfo().getString(SpaySdk.EXTRA_LAST4_FPAN))) {
                            int i3 = WakelockPlusApi + 69;
                            ColorUtilsCompanion = i3 % 128;
                            int i4 = i3 % 2;
                            break;
                        }
                    }
                    card = (Card) next;
                    int i5 = ColorUtilsCompanion + 41;
                    WakelockPlusApi = i5 % 128;
                    int i6 = i5 % 2;
                } else {
                    int i7 = WakelockPlusApi + 17;
                    ColorUtilsCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    card = null;
                }
                if (card != null) {
                    int i9 = WakelockPlusApi + 85;
                    ColorUtilsCompanion = i9 % 128;
                    if (i9 % 2 != 0) {
                        card.getCardStatus();
                        cardStatus.hashCode();
                        throw null;
                    }
                    cardStatus = card.getCardStatus();
                }
                boolean zAreEqual = !Intrinsics.areEqual(cardStatus, Card.PENDING_ACTIVATION) ? Intrinsics.areEqual(cardStatus, Card.ACTIVE) : true;
                if (!singleEmitter.isDisposed()) {
                    int i10 = ColorUtilsCompanion + 11;
                    WakelockPlusApi = i10 % 128;
                    int i11 = i10 % 2;
                    singleEmitter.onSuccess(WalletSdkInfo.copy$default(walletSdkInfo, null, null, null, null, null, null, null, zAreEqual, null, 383, null));
                }
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.card.GetCardListener
            public final void onFail(int p0, Bundle p1) {
                int i2 = 2 % 2;
                int i3 = WakelockPlusApi + 11;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    singleEmitter.isDisposed();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                if (singleEmitter.isDisposed()) {
                    return;
                }
                SingleEmitter<WalletSdkInfo> singleEmitter2 = singleEmitter;
                WalletSdkState walletSdkState = WalletSdkState.NOT_SUPPORTED;
                singleEmitter2.onError(new WalletException(new WalletSdkInfo(null, null, null, null, null, WalletEnum.SAMSUNG_PAY.getValue(), walletSdkState, false, (String) SamsungPayWalletHandler.IsEnabledMessageCompanion(BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), new Object[]{samsungPayWalletHandler}, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), -1792102390, 1792102390, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage()), 159, null)));
                int i4 = ColorUtilsCompanion + 61;
                WakelockPlusApi = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        int i2 = Messages_gKt + 75;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        final SamsungPayWalletHandler samsungPayWalletHandler = (SamsungPayWalletHandler) objArr[0];
        final WalletSdkInfo walletSdkInfo = (WalletSdkInfo) objArr[1];
        int i = 2 % 2;
        Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: br.com.xpinc.plugin.digital_wallet.SamsungPayWalletHandler$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter singleEmitter) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 87;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    SamsungPayWalletHandler.ColorUtils(this.IsEnabledMessage, walletSdkInfo, singleEmitter);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                SamsungPayWalletHandler.ColorUtils(this.IsEnabledMessage, walletSdkInfo, singleEmitter);
                int i4 = ColorUtilsCompanion + 75;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "");
        int i2 = Messages_gKt + 113;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return singleCreate;
        }
        throw null;
    }

    private static final void FlutterError(final SamsungPayWalletHandler samsungPayWalletHandler, final WalletSdkInfo walletSdkInfo, final SingleEmitter singleEmitter) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(samsungPayWalletHandler, "");
        Intrinsics.checkNotNullParameter(walletSdkInfo, "");
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        samsungPayWalletHandler.ToggleMessage.getWalletInfo(CollectionsKt.listOf((Object[]) new String[]{SpaySdk.WALLET_USER_ID, SpaySdk.DEVICE_ID}), new StatusListener() { // from class: br.com.xpinc.plugin.digital_wallet.SamsungPayWalletHandler$getWalletInfo$1$1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // com.samsung.android.sdk.samsungpay.v2.StatusListener
            public final void onSuccess(int p0, Bundle p1) {
                String string;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage;
                int i4 = i3 + 109;
                int i5 = i4 % 128;
                IsEnabledMessageCompanion = i5;
                int i6 = i4 % 2;
                if (p1 != null) {
                    int i7 = i5 + 125;
                    IsEnabledMessage = i7 % 128;
                    if (i7 % 2 != 0) {
                        p1.getString(SpaySdk.DEVICE_ID);
                        throw null;
                    }
                    string = p1.getString(SpaySdk.DEVICE_ID);
                } else {
                    int i8 = i3 + 89;
                    IsEnabledMessageCompanion = i8 % 128;
                    int i9 = i8 % 2;
                    string = null;
                }
                String string2 = p1 != null ? p1.getString(SpaySdk.WALLET_USER_ID) : null;
                if (!singleEmitter.isDisposed()) {
                    singleEmitter.onSuccess(WalletSdkInfo.copy$default(walletSdkInfo, string2, string, null, null, null, null, null, false, null, 508, null));
                }
                int i10 = IsEnabledMessage + 95;
                IsEnabledMessageCompanion = i10 % 128;
                if (i10 % 2 == 0) {
                    int i11 = 46 / 0;
                }
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.StatusListener
            public final void onFail(int p0, Bundle p1) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 89;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                if (singleEmitter.isDisposed()) {
                    return;
                }
                SingleEmitter<WalletSdkInfo> singleEmitter2 = singleEmitter;
                WalletSdkState walletSdkState = WalletSdkState.NOT_SUPPORTED;
                singleEmitter2.onError(new WalletException(new WalletSdkInfo(null, null, null, null, null, WalletEnum.SAMSUNG_PAY.getValue(), walletSdkState, false, (String) SamsungPayWalletHandler.IsEnabledMessageCompanion(BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), new Object[]{samsungPayWalletHandler}, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), -1792102390, 1792102390, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage()), 159, null)));
                int i5 = IsEnabledMessageCompanion + 5;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = Messages_gKt + 53;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 17;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.ToggleMessage.activateSamsungPay();
            return;
        }
        this.ToggleMessage.activateSamsungPay();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 11;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ToggleMessage.goToUpdatePage();
        int i4 = Messages_gKt + 53;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(GlobalScope.INSTANCE, null, null, new SamsungPayWalletHandler$checkActiveToken$1(this, null), 3, null);
        int i2 = ToggleMessageCompanion + 89;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 57 / 0;
        }
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        this.ColorUtils.setResult(-1, new Intent());
        this.ColorUtils.finish();
        int i2 = ToggleMessageCompanion + 49;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 18 / 0;
        }
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        SamsungPayWalletHandler samsungPayWalletHandler = (SamsungPayWalletHandler) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 73;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        Disposable disposable = samsungPayWalletHandler.IsEnabledMessage;
        if (disposable != null) {
            int i5 = i3 + 85;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            disposable.dispose();
            if (i6 != 0) {
                int i7 = 15 / 0;
            }
        }
        samsungPayWalletHandler.IsEnabledMessage = null;
        int i8 = Messages_gKt + 81;
        ToggleMessageCompanion = i8 % 128;
        if (i8 % 2 != 0) {
            return null;
        }
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/plugin/digital_wallet/SamsungPayWalletHandler$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void FlutterError() {
        IsEnabledMessageCompanion(BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), new Object[]{this}, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), 15719897, -15719892, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage());
    }

    public final void ColorUtilsCompanion(MethodCall p0, MethodChannel.Result p1) {
        IsEnabledMessageCompanion(BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), new Object[]{this, p0, p1}, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), 1020671097, -1020671095, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage());
    }

    private final Single<WalletSdkInfo> ToggleMessageCompanion() {
        return (Single) IsEnabledMessageCompanion(BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), new Object[]{this}, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), 745417363, -745417362, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage());
    }

    private static final SingleSource ColorUtils(SamsungPayWalletHandler samsungPayWalletHandler, WalletSdkInfo walletSdkInfo) {
        return (SingleSource) IsEnabledMessageCompanion(BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), new Object[]{samsungPayWalletHandler, walletSdkInfo}, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), -972198611, 972198614, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage());
    }

    private final Single<WalletSdkInfo> ColorUtilsCompanion(WalletSdkInfo p0) {
        return (Single) IsEnabledMessageCompanion(BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), new Object[]{this, p0}, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), -453065716, 453065720, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage());
    }

    public static final /* synthetic */ String ColorUtilsCompanion(SamsungPayWalletHandler samsungPayWalletHandler) {
        return (String) IsEnabledMessageCompanion(BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), new Object[]{samsungPayWalletHandler}, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), -1792102390, 1792102390, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage());
    }

    static {
        int i = WakelockPlusApiCompanioncodec2 + 79;
        WakelockPlusApiCodec = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(SamsungPayWalletHandler samsungPayWalletHandler, WalletSdkInfo walletSdkInfo) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 43;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSource = (SingleSource) IsEnabledMessageCompanion(BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), new Object[]{samsungPayWalletHandler, walletSdkInfo}, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), -972198611, 972198614, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage());
        int i4 = Messages_gKt + 33;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    public static /* synthetic */ void IsEnabledMessage(SamsungPayWalletHandler samsungPayWalletHandler, WalletSdkInfo walletSdkInfo, String str, SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 109;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(samsungPayWalletHandler, walletSdkInfo, str, singleEmitter);
        int i4 = Messages_gKt + 75;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtils(SamsungPayWalletHandler samsungPayWalletHandler, MethodChannel.Result result, WalletSdkInfo walletSdkInfo) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 59;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(samsungPayWalletHandler, result, walletSdkInfo);
        int i4 = ToggleMessageCompanion + 17;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ WalletSdkInfo ColorUtils(SamsungPayWalletHandler samsungPayWalletHandler, MethodChannel.Result result, Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 97;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WalletSdkInfo walletSdkInfoFlutterError = FlutterError(samsungPayWalletHandler, result, th);
        int i4 = Messages_gKt + 47;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 98 / 0;
        }
        return walletSdkInfoFlutterError;
    }

    public static /* synthetic */ void ColorUtils(SamsungPayWalletHandler samsungPayWalletHandler, WalletSdkInfo walletSdkInfo, SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 15;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(samsungPayWalletHandler, walletSdkInfo, singleEmitter);
        if (i3 == 0) {
            int i4 = 50 / 0;
        }
        int i5 = ToggleMessageCompanion + 21;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 14 / 0;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        static {
            int[] iArr = new int[CardNetwork.values().length];
            iArr[CardNetwork.VISA.ordinal()] = 1;
            iArr[CardNetwork.MASTERCARD.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
            int i = ColorUtils + 121;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(SamsungPayWalletHandler samsungPayWalletHandler, String str, WalletSdkInfo walletSdkInfo) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 7;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(samsungPayWalletHandler, str, walletSdkInfo);
        int i4 = ToggleMessageCompanion + 87;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 26 / 0;
        }
        return singleSourceIsEnabledMessageCompanion;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(SamsungPayWalletHandler samsungPayWalletHandler, SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 105;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(samsungPayWalletHandler, singleEmitter);
        int i4 = Messages_gKt + 101;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 60 / 0;
        }
    }
}
