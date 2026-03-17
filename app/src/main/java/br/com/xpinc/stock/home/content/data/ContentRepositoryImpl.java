package br.com.xpinc.stock.home.content.data;

import br.com.xpinc.stock.home.content.data.model.ContentResponse;
import br.com.xpinc.stock.home.content.domain.model.Content;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/home/content/data/ContentRepositoryImpl;", "Lbr/com/xpinc/stock/home/content/data/ContentRepository;", "Lbr/com/xpinc/stock/home/content/data/ContentService;", "p0", "<init>", "(Lbr/com/xpinc/stock/home/content/data/ContentService;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/home/content/domain/model/Content;", "FlutterError", "()Lio/reactivex/Single;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/home/content/data/ContentService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ContentRepositoryImpl implements ContentRepository {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final ContentService IsEnabledMessageCompanion;

    @Inject
    public ContentRepositoryImpl(ContentService contentService) {
        Intrinsics.checkNotNullParameter(contentService, "");
        this.IsEnabledMessageCompanion = contentService;
    }

    private static final Content IsEnabledMessageCompanion(Function1 function1, Object obj) {
        Content content;
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            content = (Content) function1.invoke(obj);
            int i3 = 57 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            content = (Content) function1.invoke(obj);
        }
        int i4 = IsEnabledMessage + 89;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 6 / 0;
        }
        return content;
    }

    @Override // br.com.xpinc.stock.home.content.data.ContentRepository
    public final Single<Content> FlutterError() {
        int i = 2 % 2;
        Single<ContentResponse> singleFlutterError = this.IsEnabledMessageCompanion.FlutterError();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.home.content.data.ContentRepositoryImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 105;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Content contentColorUtilsCompanion = ContentRepositoryImpl.ColorUtilsCompanion((ContentResponse) obj);
                int i5 = FlutterError + 3;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return contentColorUtilsCompanion;
            }
        };
        Single map = singleFlutterError.map(new Function() { // from class: br.com.xpinc.stock.home.content.data.ContentRepositoryImpl$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 117;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Content contentColorUtilsCompanion = ContentRepositoryImpl.ColorUtilsCompanion(function1, obj);
                int i5 = IsEnabledMessage + 39;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return contentColorUtilsCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessage + 75;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Content FlutterError(ContentResponse contentResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(contentResponse, "");
        Content domain = contentResponse.toDomain();
        int i4 = ColorUtils + 59;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return domain;
        }
        throw null;
    }

    public static /* synthetic */ Content ColorUtilsCompanion(ContentResponse contentResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Content contentFlutterError = FlutterError(contentResponse);
        int i4 = ColorUtils + 25;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return contentFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Content ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Content contentIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        int i4 = ColorUtils + 119;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return contentIsEnabledMessageCompanion;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
