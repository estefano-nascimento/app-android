package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.Internal;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
abstract class ListFieldSchema {
    private static final ListFieldSchema ColorUtilsCompanion;
    private static final ListFieldSchema FlutterError;

    abstract void ColorUtils(Object obj, long j);

    abstract <L> void FlutterError(Object obj, Object obj2, long j);

    abstract <L> List<L> IsEnabledMessage(Object obj, long j);

    /* synthetic */ ListFieldSchema(byte b) {
        this();
    }

    private ListFieldSchema() {
    }

    static {
        byte b = 0;
        FlutterError = new ListFieldSchemaFull(b);
        ColorUtilsCompanion = new ListFieldSchemaLite(b);
    }

    static final class ListFieldSchemaFull extends ListFieldSchema {
        private static final Class<?> IsEnabledMessageCompanion = Collections.unmodifiableList(Collections.emptyList()).getClass();

        private ListFieldSchemaFull() {
            super((byte) 0);
        }

        /* synthetic */ ListFieldSchemaFull(byte b) {
            this();
        }

        @Override // androidx.content.preferences.protobuf.ListFieldSchema
        final <L> List<L> IsEnabledMessage(Object obj, long j) {
            return ColorUtils(obj, j, 10);
        }

        @Override // androidx.content.preferences.protobuf.ListFieldSchema
        final void ColorUtils(Object obj, long j) {
            Object objUnmodifiableList;
            List list = (List) UnsafeUtil.WakelockPlusApi(obj, j);
            if (list instanceof LazyStringList) {
                objUnmodifiableList = ((LazyStringList) list).ColorUtilsCompanion();
            } else {
                if (IsEnabledMessageCompanion.isAssignableFrom(list.getClass())) {
                    return;
                }
                if ((list instanceof PrimitiveNonBoxingCollection) && (list instanceof Internal.ProtobufList)) {
                    Internal.ProtobufList protobufList = (Internal.ProtobufList) list;
                    if (protobufList.IsEnabledMessageCompanion()) {
                        protobufList.ColorUtils();
                        return;
                    }
                    return;
                }
                objUnmodifiableList = Collections.unmodifiableList(list);
            }
            UnsafeUtil.ColorUtilsCompanion(obj, j, objUnmodifiableList);
        }

        private static <L> List<L> ColorUtils(Object obj, long j, int i) {
            AbstractCollection lazyStringArrayList;
            List<L> arrayList;
            List<L> list = (List) UnsafeUtil.WakelockPlusApi(obj, j);
            if (list.isEmpty()) {
                if (list instanceof LazyStringList) {
                    arrayList = new LazyStringArrayList(i);
                } else if ((list instanceof PrimitiveNonBoxingCollection) && (list instanceof Internal.ProtobufList)) {
                    arrayList = ((Internal.ProtobufList) list).IsEnabledMessage(i);
                } else {
                    arrayList = new ArrayList<>(i);
                }
                UnsafeUtil.ColorUtilsCompanion(obj, j, arrayList);
                return arrayList;
            }
            if (IsEnabledMessageCompanion.isAssignableFrom(list.getClass())) {
                lazyStringArrayList = new ArrayList(list.size() + i);
                lazyStringArrayList.addAll(list);
                UnsafeUtil.ColorUtilsCompanion(obj, j, lazyStringArrayList);
            } else if (list instanceof UnmodifiableLazyStringList) {
                lazyStringArrayList = new LazyStringArrayList(list.size() + i);
                lazyStringArrayList.addAll((UnmodifiableLazyStringList) list);
                UnsafeUtil.ColorUtilsCompanion(obj, j, lazyStringArrayList);
            } else {
                if (!(list instanceof PrimitiveNonBoxingCollection) || !(list instanceof Internal.ProtobufList)) {
                    return list;
                }
                Internal.ProtobufList protobufList = (Internal.ProtobufList) list;
                if (protobufList.IsEnabledMessageCompanion()) {
                    return list;
                }
                Internal.ProtobufList protobufListIsEnabledMessage = protobufList.IsEnabledMessage(list.size() + i);
                UnsafeUtil.ColorUtilsCompanion(obj, j, protobufListIsEnabledMessage);
                return protobufListIsEnabledMessage;
            }
            return (List<L>) lazyStringArrayList;
        }

        @Override // androidx.content.preferences.protobuf.ListFieldSchema
        final <E> void FlutterError(Object obj, Object obj2, long j) {
            List list = (List) UnsafeUtil.WakelockPlusApi(obj2, j);
            List listColorUtils = ColorUtils(obj, j, list.size());
            int size = listColorUtils.size();
            int size2 = list.size();
            if (size > 0 && size2 > 0) {
                listColorUtils.addAll(list);
            }
            if (size > 0) {
                list = listColorUtils;
            }
            UnsafeUtil.ColorUtilsCompanion(obj, j, list);
        }
    }

    static final class ListFieldSchemaLite extends ListFieldSchema {
        private ListFieldSchemaLite() {
            super((byte) 0);
        }

        /* synthetic */ ListFieldSchemaLite(byte b) {
            this();
        }

        @Override // androidx.content.preferences.protobuf.ListFieldSchema
        final void ColorUtils(Object obj, long j) {
            ((Internal.ProtobufList) UnsafeUtil.WakelockPlusApi(obj, j)).ColorUtils();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r0v3, types: [androidx.datastore.preferences.protobuf.Internal$ProtobufList] */
        /* JADX WARN: Type inference failed for: r0v5 */
        /* JADX WARN: Type inference failed for: r0v6 */
        /* JADX WARN: Type inference failed for: r0v7 */
        /* JADX WARN: Type inference failed for: r0v8 */
        /* JADX WARN: Type inference failed for: r0v9 */
        /* JADX WARN: Type inference failed for: r6v2, types: [androidx.datastore.preferences.protobuf.Internal$ProtobufList, java.util.Collection] */
        /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r6v4 */
        @Override // androidx.content.preferences.protobuf.ListFieldSchema
        final <E> void FlutterError(Object obj, Object obj2, long j) {
            Internal.ProtobufList protobufList = (Internal.ProtobufList) UnsafeUtil.WakelockPlusApi(obj, j);
            ?? r6 = (Internal.ProtobufList) UnsafeUtil.WakelockPlusApi(obj2, j);
            int size = protobufList.size();
            int size2 = r6.size();
            ?? r0 = protobufList;
            r0 = protobufList;
            if (size > 0 && size2 > 0) {
                boolean zIsEnabledMessageCompanion = protobufList.IsEnabledMessageCompanion();
                ?? IsEnabledMessage = protobufList;
                if (!zIsEnabledMessageCompanion) {
                    IsEnabledMessage = protobufList.IsEnabledMessage(size2 + size);
                }
                IsEnabledMessage.addAll(r6);
                r0 = IsEnabledMessage;
            }
            if (size > 0) {
                r6 = r0;
            }
            UnsafeUtil.ColorUtilsCompanion(obj, j, (Object) r6);
        }

        @Override // androidx.content.preferences.protobuf.ListFieldSchema
        final <L> List<L> IsEnabledMessage(Object obj, long j) {
            Internal.ProtobufList protobufList = (Internal.ProtobufList) UnsafeUtil.WakelockPlusApi(obj, j);
            if (protobufList.IsEnabledMessageCompanion()) {
                return protobufList;
            }
            int size = protobufList.size();
            Internal.ProtobufList protobufListIsEnabledMessage = protobufList.IsEnabledMessage(size == 0 ? 10 : size * 2);
            UnsafeUtil.ColorUtilsCompanion(obj, j, protobufListIsEnabledMessage);
            return protobufListIsEnabledMessage;
        }
    }

    static ListFieldSchema FlutterError() {
        return ColorUtilsCompanion;
    }

    static ListFieldSchema IsEnabledMessage() {
        return FlutterError;
    }
}
