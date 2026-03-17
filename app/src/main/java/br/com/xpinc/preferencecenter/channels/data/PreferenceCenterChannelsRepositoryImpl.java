package br.com.xpinc.preferencecenter.channels.data;

import br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterChannelUpdateRequest;
import br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterChannels;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\t\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\t\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/data/PreferenceCenterChannelsRepositoryImpl;", "Lbr/com/xpinc/preferencecenter/channels/data/PreferenceCenterChannelsRepository;", "Lbr/com/xpinc/preferencecenter/channels/data/PreferenceCenterChannelsService;", "p0", "<init>", "(Lbr/com/xpinc/preferencecenter/channels/data/PreferenceCenterChannelsService;)V", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannels;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannelUpdateRequest;", "Lio/reactivex/Completable;", "(Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannelUpdateRequest;)Lio/reactivex/Completable;", "FlutterError", "Lbr/com/xpinc/preferencecenter/channels/data/PreferenceCenterChannelsService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PreferenceCenterChannelsRepositoryImpl implements PreferenceCenterChannelsRepository {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final PreferenceCenterChannelsService FlutterError;

    @Inject
    public PreferenceCenterChannelsRepositoryImpl(PreferenceCenterChannelsService preferenceCenterChannelsService) {
        Intrinsics.checkNotNullParameter(preferenceCenterChannelsService, "");
        this.FlutterError = preferenceCenterChannelsService;
    }

    @Override // br.com.xpinc.preferencecenter.channels.data.PreferenceCenterChannelsRepository
    public final Single<PreferenceCenterChannels> IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<PreferenceCenterChannels> singleIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion(p0);
        int i4 = ColorUtils + 101;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleIsEnabledMessageCompanion;
    }

    private static final CompletableSource ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        CompletableSource completableSource = (CompletableSource) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 1;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 38 / 0;
        }
        return completableSource;
    }

    @Override // br.com.xpinc.preferencecenter.channels.data.PreferenceCenterChannelsRepository
    public final Completable IsEnabledMessageCompanion(PreferenceCenterChannelUpdateRequest p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<Response<Unit>> singleFlutterError = this.FlutterError.FlutterError(PreferenceCenterChannelsService.PREFERENCE_CENTER_CHANNELS_PUT_URL, p0);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.preferencecenter.channels.data.PreferenceCenterChannelsRepositoryImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws Exception {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 35;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                CompletableSource completableSourceFlutterError = PreferenceCenterChannelsRepositoryImpl.FlutterError((Response) obj);
                int i5 = ColorUtils + 33;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return completableSourceFlutterError;
                }
                throw null;
            }
        };
        Completable completableFlatMapCompletable = singleFlutterError.flatMapCompletable(new Function() { // from class: br.com.xpinc.preferencecenter.channels.data.PreferenceCenterChannelsRepositoryImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 15;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                CompletableSource completableSourceColorUtilsCompanion = PreferenceCenterChannelsRepositoryImpl.ColorUtilsCompanion(function1, obj);
                int i5 = ColorUtilsCompanion + 35;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return completableSourceColorUtilsCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableFlatMapCompletable, "");
        int i2 = ColorUtils + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return completableFlatMapCompletable;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final CompletableSource IsEnabledMessageCompanion(Response response) throws Exception {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        if (response.rawResponse.isSuccessful()) {
            return Completable.complete();
        }
        int iCode = response.rawResponse.code();
        ResponseBody responseBody = response.errorBody;
        String strString = null;
        if (responseBody != null) {
            int i4 = ColorUtils + 75;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                responseBody.string();
                strString.hashCode();
                throw null;
            }
            strString = responseBody.string();
        }
        StringBuilder sb = new StringBuilder("Preference Center Update Channels Failed: ");
        sb.append(iCode);
        sb.append(" - ");
        sb.append(strString);
        return Completable.error(new IOException(sb.toString()));
    }

    public static /* synthetic */ CompletableSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CompletableSource completableSourceColorUtils = ColorUtils(function1, obj);
        int i4 = ColorUtils + 113;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return completableSourceColorUtils;
    }

    public static /* synthetic */ CompletableSource FlutterError(Response response) throws Exception {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(response);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        CompletableSource completableSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(response);
        int i3 = IsEnabledMessageCompanion + 49;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return completableSourceIsEnabledMessageCompanion;
    }
}
