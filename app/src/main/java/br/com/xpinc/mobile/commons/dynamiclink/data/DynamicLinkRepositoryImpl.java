package br.com.xpinc.mobile.commons.dynamiclink.data;

import android.net.Uri;
import br.com.xpinc.mobile.commons.dynamiclink.domain.SelectedDynamicLinkEnvironment;
import br.com.xpinc.mobile.commons.dynamiclink.models.DynamicLinkModel;
import br.com.xpinc.mobile.commons.dynamiclink.models.GoogleAnalyticsModel;
import br.com.xpinc.mobile.commons.dynamiclink.models.SocialMetaTag;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.dynamiclinks.DynamicLink;
import com.google.firebase.dynamiclinks.FirebaseDynamicLinks;
import com.google.firebase.dynamiclinks.ShortDynamicLink;
import com.google.firebase.dynamiclinks.ktx.FirebaseDynamicLinksKt;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.JsonToStringWriter;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/mobile/commons/dynamiclink/data/DynamicLinkRepositoryImpl;", "Lbr/com/xpinc/mobile/commons/dynamiclink/data/DynamicLinkRepository;", "Lbr/com/xpinc/mobile/commons/dynamiclink/domain/SelectedDynamicLinkEnvironment;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/dynamiclink/domain/SelectedDynamicLinkEnvironment;)V", "Lbr/com/xpinc/mobile/commons/dynamiclink/models/DynamicLinkModel;", "Lio/reactivex/Single;", "", "IsEnabledMessage", "(Lbr/com/xpinc/mobile/commons/dynamiclink/models/DynamicLinkModel;)Lio/reactivex/Single;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/mobile/commons/dynamiclink/models/DynamicLinkModel;)Ljava/lang/String;", "Lcom/google/firebase/dynamiclinks/DynamicLink$Builder;", "ColorUtils", "(Lbr/com/xpinc/mobile/commons/dynamiclink/models/DynamicLinkModel;)Lcom/google/firebase/dynamiclinks/DynamicLink$Builder;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/dynamiclink/domain/SelectedDynamicLinkEnvironment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DynamicLinkRepositoryImpl implements DynamicLinkRepository {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SelectedDynamicLinkEnvironment IsEnabledMessage;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i4;
        int i8 = (~(i7 | i2)) | i;
        int i9 = ~i2;
        int i10 = ~i;
        int i11 = (~(i9 | i10)) | i4;
        int i12 = (~(i | i9 | i4)) | (~(i7 | i9 | i10)) | (~(i10 | i2 | i4));
        int i13 = i2 + i4 + i5 + ((-104759182) * i3) + ((-453318476) * i6);
        int i14 = i13 * i13;
        int i15 = (i2 * 1504131295) + 1805123584 + (1504131295 * i4) + (179255518 * i8) + ((-358511036) * i11) + ((-179255518) * i12) + (1324875776 * i5) + (711983104 * i3) + (1180696576 * i6) + (1022754816 * i14);
        int i16 = ((i2 * (-1431886989)) - 1507491630) + (i4 * (-1431886989)) + (i8 * (-122)) + (i11 * 244) + (i12 * 122) + (i5 * (-1431886867)) + (i3 * 722567050) + (i6 * (-1618605404)) + (i14 * 297664512);
        int i17 = i15 + (i16 * i16 * (-277217280));
        return i17 != 1 ? i17 != 2 ? IsEnabledMessageCompanion(objArr) : ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr);
    }

    @Inject
    public DynamicLinkRepositoryImpl(SelectedDynamicLinkEnvironment selectedDynamicLinkEnvironment) {
        Intrinsics.checkNotNullParameter(selectedDynamicLinkEnvironment, "");
        this.IsEnabledMessage = selectedDynamicLinkEnvironment;
    }

    @Override // br.com.xpinc.mobile.commons.dynamiclink.data.DynamicLinkRepository
    public final Single<String> IsEnabledMessage(final DynamicLinkModel p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<String> singleCreate = Single.create(new SingleOnSubscribe() { // from class: br.com.xpinc.mobile.commons.dynamiclink.data.DynamicLinkRepositoryImpl$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter singleEmitter) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 51;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                DynamicLinkRepositoryImpl.ColorUtils(this.ColorUtilsCompanion, p0, singleEmitter);
                int i5 = ColorUtils + 47;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 27 / 0;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "");
        int i2 = IsEnabledMessageCompanion + 51;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return singleCreate;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 19;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        SingleEmitter singleEmitter = (SingleEmitter) objArr[0];
        DynamicLinkRepositoryImpl dynamicLinkRepositoryImpl = (DynamicLinkRepositoryImpl) objArr[1];
        DynamicLinkModel dynamicLinkModel = (DynamicLinkModel) objArr[2];
        ShortDynamicLink shortDynamicLink = (ShortDynamicLink) objArr[3];
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(singleEmitter, "");
            Intrinsics.checkNotNullParameter(dynamicLinkRepositoryImpl, "");
            Intrinsics.checkNotNullParameter(dynamicLinkModel, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        Intrinsics.checkNotNullParameter(dynamicLinkRepositoryImpl, "");
        Intrinsics.checkNotNullParameter(dynamicLinkModel, "");
        if (shortDynamicLink == null || shortDynamicLink.getShortLink() == null) {
            singleEmitter.onSuccess(dynamicLinkRepositoryImpl.IsEnabledMessageCompanion(dynamicLinkModel));
        } else {
            singleEmitter.onSuccess(String.valueOf(shortDynamicLink.getShortLink()));
        }
        Unit unit = Unit.INSTANCE;
        int i3 = ColorUtils + 25;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    private static final void IsEnabledMessageCompanion(final DynamicLinkRepositoryImpl dynamicLinkRepositoryImpl, final DynamicLinkModel dynamicLinkModel, final SingleEmitter singleEmitter) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dynamicLinkRepositoryImpl, "");
        Intrinsics.checkNotNullParameter(dynamicLinkModel, "");
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        Task<ShortDynamicLink> taskBuildShortDynamicLink = dynamicLinkRepositoryImpl.ColorUtils(dynamicLinkModel).buildShortDynamicLink();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.commons.dynamiclink.data.DynamicLinkRepositoryImpl$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 47;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleEmitter singleEmitter2 = singleEmitter;
                if (i4 != 0) {
                    return DynamicLinkRepositoryImpl.ColorUtils(singleEmitter2, dynamicLinkRepositoryImpl, dynamicLinkModel, (ShortDynamicLink) obj);
                }
                Unit unitColorUtils = DynamicLinkRepositoryImpl.ColorUtils(singleEmitter2, dynamicLinkRepositoryImpl, dynamicLinkModel, (ShortDynamicLink) obj);
                int i5 = 54 / 0;
                return unitColorUtils;
            }
        };
        taskBuildShortDynamicLink.addOnSuccessListener(new OnSuccessListener() { // from class: br.com.xpinc.mobile.commons.dynamiclink.data.DynamicLinkRepositoryImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 57;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                DynamicLinkRepositoryImpl.FlutterError(function1, obj);
                int i5 = IsEnabledMessage + 99;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: br.com.xpinc.mobile.commons.dynamiclink.data.DynamicLinkRepositoryImpl$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 67;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                DynamicLinkRepositoryImpl.IsEnabledMessageCompanion(singleEmitter, dynamicLinkRepositoryImpl, dynamicLinkModel, exc);
                int i5 = FlutterError + 49;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 82 / 0;
                }
            }
        });
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ColorUtilsCompanion(SingleEmitter singleEmitter, DynamicLinkRepositoryImpl dynamicLinkRepositoryImpl, DynamicLinkModel dynamicLinkModel, Exception exc) {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        Intrinsics.checkNotNullParameter(dynamicLinkRepositoryImpl, "");
        Intrinsics.checkNotNullParameter(dynamicLinkModel, "");
        Intrinsics.checkNotNullParameter(exc, "");
        singleEmitter.onSuccess(dynamicLinkRepositoryImpl.IsEnabledMessageCompanion(dynamicLinkModel));
        int i4 = ColorUtils + 55;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 83 / 0;
        }
    }

    private String IsEnabledMessageCompanion(DynamicLinkModel p0) {
        String string;
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            string = ColorUtils(p0).buildDynamicLink().getUri().toString();
            Intrinsics.checkNotNullExpressionValue(string, "");
            int i3 = 8 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            string = ColorUtils(p0).buildDynamicLink().getUri().toString();
            Intrinsics.checkNotNullExpressionValue(string, "");
        }
        int i4 = ColorUtils + 79;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    private final DynamicLink.Builder ColorUtils(DynamicLinkModel p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        DynamicLink.Builder builderCreateDynamicLink = FirebaseDynamicLinks.getInstance().createDynamicLink();
        builderCreateDynamicLink.setLink(Uri.parse(p0.getLink()));
        String domainUrlPrefix = p0.getDomainUrlPrefix();
        if (domainUrlPrefix == null) {
            int i4 = IsEnabledMessageCompanion + 75;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            domainUrlPrefix = this.IsEnabledMessage.IsEnabledMessage().ColorUtilsCompanion();
        }
        builderCreateDynamicLink.setDomainUriPrefix(domainUrlPrefix);
        Intrinsics.checkNotNull(builderCreateDynamicLink);
        FirebaseDynamicLinksKt.androidParameters(builderCreateDynamicLink, new Function1() { // from class: br.com.xpinc.mobile.commons.dynamiclink.data.DynamicLinkRepositoryImpl$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessageCompanion + 123;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                Unit unit = (Unit) DynamicLinkRepositoryImpl.FlutterError(JsonToStringWriter.IsEnabledMessage(), -1521953617, JsonToStringWriter.IsEnabledMessage(), 1521953617, JsonToStringWriter.IsEnabledMessage(), new Object[]{(DynamicLink.AndroidParameters.Builder) obj}, JsonToStringWriter.IsEnabledMessage());
                int i9 = ColorUtilsCompanion + 121;
                IsEnabledMessageCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    int i10 = 41 / 0;
                }
                return unit;
            }
        });
        String iosBundleId = p0.getIosBundleId();
        if (iosBundleId == null) {
            iosBundleId = this.IsEnabledMessage.IsEnabledMessage().ColorUtils();
        }
        FirebaseDynamicLinksKt.iosParameters(builderCreateDynamicLink, iosBundleId, new Function1() { // from class: br.com.xpinc.mobile.commons.dynamiclink.data.DynamicLinkRepositoryImpl$$ExternalSyntheticLambda4
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = FlutterError + 71;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                Unit unitColorUtils = DynamicLinkRepositoryImpl.ColorUtils((DynamicLink.IosParameters.Builder) obj);
                int i9 = IsEnabledMessage + 77;
                FlutterError = i9 % 128;
                if (i9 % 2 == 0) {
                    int i10 = 74 / 0;
                }
                return unitColorUtils;
            }
        });
        final SocialMetaTag socialMetaTag = p0.getSocialMetaTag();
        if (socialMetaTag != null) {
            FirebaseDynamicLinksKt.socialMetaTagParameters(builderCreateDynamicLink, new Function1() { // from class: br.com.xpinc.mobile.commons.dynamiclink.data.DynamicLinkRepositoryImpl$$ExternalSyntheticLambda5
                private static int ColorUtils = 0;
                private static int IsEnabledMessage = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i6 = 2 % 2;
                    int i7 = IsEnabledMessage + 3;
                    ColorUtils = i7 % 128;
                    int i8 = i7 % 2;
                    SocialMetaTag socialMetaTag2 = socialMetaTag;
                    DynamicLink.SocialMetaTagParameters.Builder builder = (DynamicLink.SocialMetaTagParameters.Builder) obj;
                    if (i8 == 0) {
                        return DynamicLinkRepositoryImpl.ColorUtils(socialMetaTag2, builder);
                    }
                    Unit unitColorUtils = DynamicLinkRepositoryImpl.ColorUtils(socialMetaTag2, builder);
                    int i9 = 16 / 0;
                    return unitColorUtils;
                }
            });
        }
        final GoogleAnalyticsModel googleAnalyticsModel = p0.getGoogleAnalyticsModel();
        if (googleAnalyticsModel != null) {
            FirebaseDynamicLinksKt.googleAnalyticsParameters(builderCreateDynamicLink, new Function1() { // from class: br.com.xpinc.mobile.commons.dynamiclink.data.DynamicLinkRepositoryImpl$$ExternalSyntheticLambda6
                private static int ColorUtils = 1;
                private static int IsEnabledMessage;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i6 = 2 % 2;
                    int i7 = IsEnabledMessage + 69;
                    ColorUtils = i7 % 128;
                    int i8 = i7 % 2;
                    Unit unitFlutterError = DynamicLinkRepositoryImpl.FlutterError(googleAnalyticsModel, (DynamicLink.GoogleAnalyticsParameters.Builder) obj);
                    int i9 = IsEnabledMessage + 3;
                    ColorUtils = i9 % 128;
                    int i10 = i9 % 2;
                    return unitFlutterError;
                }
            });
            int i6 = IsEnabledMessageCompanion + 125;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        }
        Intrinsics.checkNotNullExpressionValue(builderCreateDynamicLink, "");
        int i8 = ColorUtils + 19;
        IsEnabledMessageCompanion = i8 % 128;
        if (i8 % 2 == 0) {
            return builderCreateDynamicLink;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        DynamicLink.AndroidParameters.Builder builder = (DynamicLink.AndroidParameters.Builder) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(builder, "");
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 19;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit IsEnabledMessageCompanion(DynamicLink.IosParameters.Builder builder) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(builder, "");
            unit = Unit.INSTANCE;
            int i3 = 97 / 0;
        } else {
            Intrinsics.checkNotNullParameter(builder, "");
            unit = Unit.INSTANCE;
        }
        int i4 = ColorUtils + 43;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 86 / 0;
        }
        return unit;
    }

    private static final Unit ColorUtilsCompanion(SocialMetaTag socialMetaTag, DynamicLink.SocialMetaTagParameters.Builder builder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(socialMetaTag, "");
        Intrinsics.checkNotNullParameter(builder, "");
        String title = socialMetaTag.getTitle();
        if (title != null) {
            int i2 = IsEnabledMessageCompanion + 113;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                builder.setTitle(title);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            builder.setTitle(title);
        }
        String description = socialMetaTag.getDescription();
        if (description != null) {
            builder.setDescription(description);
            int i3 = IsEnabledMessageCompanion + 33;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 5 / 3;
            }
        }
        String imageUrl = socialMetaTag.getImageUrl();
        if (imageUrl != null) {
            int i5 = ColorUtils + 115;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                builder.setImageUrl(DeeplinkExtensionsKt.IsEnabledMessageCompanion(imageUrl));
                int i6 = 23 / 0;
            } else {
                builder.setImageUrl(DeeplinkExtensionsKt.IsEnabledMessageCompanion(imageUrl));
            }
            int i7 = ColorUtils + 125;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
        }
        return Unit.INSTANCE;
    }

    private static final Unit IsEnabledMessage(GoogleAnalyticsModel googleAnalyticsModel, DynamicLink.GoogleAnalyticsParameters.Builder builder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(googleAnalyticsModel, "");
        Intrinsics.checkNotNullParameter(builder, "");
        String source = googleAnalyticsModel.getSource();
        if (source != null) {
            builder.setSource(source);
            int i2 = ColorUtils + 115;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 3 / 4;
            }
        }
        String medium = googleAnalyticsModel.getMedium();
        if (medium != null) {
            builder.setMedium(medium);
        }
        String campaign = googleAnalyticsModel.getCampaign();
        if (campaign != null) {
            int i4 = IsEnabledMessageCompanion + 101;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                builder.setCampaign(campaign);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            builder.setCampaign(campaign);
            int i5 = IsEnabledMessageCompanion + 1;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        }
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        DynamicLink.AndroidParameters.Builder builder = (DynamicLink.AndroidParameters.Builder) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        Unit unit = (Unit) FlutterError(JsonToStringWriter.IsEnabledMessage(), 643333383, JsonToStringWriter.IsEnabledMessage(), -643333382, JsonToStringWriter.IsEnabledMessage(), new Object[]{builder}, JsonToStringWriter.IsEnabledMessage());
        int i3 = IsEnabledMessageCompanion + 53;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static final Unit ColorUtils(DynamicLink.AndroidParameters.Builder builder) {
        return (Unit) FlutterError(JsonToStringWriter.IsEnabledMessage(), 643333383, JsonToStringWriter.IsEnabledMessage(), -643333382, JsonToStringWriter.IsEnabledMessage(), new Object[]{builder}, JsonToStringWriter.IsEnabledMessage());
    }

    private static final Unit ColorUtilsCompanion(SingleEmitter singleEmitter, DynamicLinkRepositoryImpl dynamicLinkRepositoryImpl, DynamicLinkModel dynamicLinkModel, ShortDynamicLink shortDynamicLink) {
        return (Unit) FlutterError(JsonToStringWriter.IsEnabledMessage(), 1762247974, JsonToStringWriter.IsEnabledMessage(), -1762247972, JsonToStringWriter.IsEnabledMessage(), new Object[]{singleEmitter, dynamicLinkRepositoryImpl, dynamicLinkModel, shortDynamicLink}, JsonToStringWriter.IsEnabledMessage());
    }

    public static /* synthetic */ Unit ColorUtils(SingleEmitter singleEmitter, DynamicLinkRepositoryImpl dynamicLinkRepositoryImpl, DynamicLinkModel dynamicLinkModel, ShortDynamicLink shortDynamicLink) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) FlutterError(JsonToStringWriter.IsEnabledMessage(), 1762247974, JsonToStringWriter.IsEnabledMessage(), -1762247972, JsonToStringWriter.IsEnabledMessage(), new Object[]{singleEmitter, dynamicLinkRepositoryImpl, dynamicLinkModel, shortDynamicLink}, JsonToStringWriter.IsEnabledMessage());
        int i4 = IsEnabledMessageCompanion + 91;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit FlutterError(GoogleAnalyticsModel googleAnalyticsModel, DynamicLink.GoogleAnalyticsParameters.Builder builder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(googleAnalyticsModel, builder);
        int i4 = IsEnabledMessageCompanion + 27;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 98 / 0;
        }
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit ColorUtils(DynamicLink.IosParameters.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(builder);
        if (i3 != 0) {
            int i4 = 18 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(SingleEmitter singleEmitter, DynamicLinkRepositoryImpl dynamicLinkRepositoryImpl, DynamicLinkModel dynamicLinkModel, Exception exc) {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(singleEmitter, dynamicLinkRepositoryImpl, dynamicLinkModel, exc);
        int i4 = IsEnabledMessageCompanion + 65;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtils(SocialMetaTag socialMetaTag, DynamicLink.SocialMetaTagParameters.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(socialMetaTag, builder);
        int i4 = IsEnabledMessageCompanion + 41;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 11 / 0;
        }
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        int i4 = ColorUtils + 99;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void ColorUtils(DynamicLinkRepositoryImpl dynamicLinkRepositoryImpl, DynamicLinkModel dynamicLinkModel, SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(dynamicLinkRepositoryImpl, dynamicLinkModel, singleEmitter);
        int i4 = IsEnabledMessageCompanion + 71;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessage(DynamicLink.AndroidParameters.Builder builder) {
        return (Unit) FlutterError(JsonToStringWriter.IsEnabledMessage(), -1521953617, JsonToStringWriter.IsEnabledMessage(), 1521953617, JsonToStringWriter.IsEnabledMessage(), new Object[]{builder}, JsonToStringWriter.IsEnabledMessage());
    }
}
