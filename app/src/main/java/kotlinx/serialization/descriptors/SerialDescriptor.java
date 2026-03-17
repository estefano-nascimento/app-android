package kotlinx.serialization.descriptors;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlinx.serialization.ExperimentalSerializationApi;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\nH'¢\u0006\u0004\b\u0006\u0010\u000bJ\u0017\u0010\f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00028'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0012R\u0014\u0010\b\u001a\u00020\u000e8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0014R\u0014\u0010\u000f\u001a\u00020\u000e8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0014R\u0014\u0010\f\u001a\u00020\u00168'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\n8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0018"}, d2 = {"Lkotlinx/serialization/descriptors/SerialDescriptor;", "", "", "p0", "", "", "ColorUtils", "(I)Ljava/util/List;", "ColorUtilsCompanion", "(I)Lkotlinx/serialization/descriptors/SerialDescriptor;", "", "(Ljava/lang/String;)I", "IsEnabledMessage", "(I)Ljava/lang/String;", "", "FlutterError", "(I)Z", "()Ljava/util/List;", "()I", "IsEnabledMessageCompanion", "()Z", "WakelockPlusApiCompanion", "Lkotlinx/serialization/descriptors/SerialKind;", "()Lkotlinx/serialization/descriptors/SerialKind;", "()Ljava/lang/String;", "Messages_gKt"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface SerialDescriptor {
    @ExperimentalSerializationApi
    int ColorUtils(String p0);

    @ExperimentalSerializationApi
    List<Annotation> ColorUtils(int p0);

    boolean ColorUtils();

    List<Annotation> ColorUtilsCompanion();

    @ExperimentalSerializationApi
    SerialDescriptor ColorUtilsCompanion(int p0);

    int FlutterError();

    @ExperimentalSerializationApi
    boolean FlutterError(int p0);

    String IsEnabledMessage();

    @ExperimentalSerializationApi
    String IsEnabledMessage(int p0);

    SerialKind IsEnabledMessageCompanion();

    boolean WakelockPlusApiCompanion();

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class DefaultImpls {
        public static boolean ColorUtilsCompanion() {
            return false;
        }

        public static boolean IsEnabledMessage() {
            return false;
        }

        public static List<Annotation> FlutterError() {
            return CollectionsKt.emptyList();
        }
    }
}
