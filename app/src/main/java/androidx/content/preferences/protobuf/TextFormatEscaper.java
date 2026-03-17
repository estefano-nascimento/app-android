package androidx.content.preferences.protobuf;

/* JADX INFO: loaded from: classes2.dex */
final class TextFormatEscaper {

    interface ByteSequence {
        byte ColorUtils(int i);

        int FlutterError();
    }

    private TextFormatEscaper() {
    }

    static String ColorUtils(final ByteString byteString) {
        ByteSequence byteSequence = new ByteSequence() { // from class: androidx.datastore.preferences.protobuf.TextFormatEscaper.1
            @Override // androidx.datastore.preferences.protobuf.TextFormatEscaper.ByteSequence
            public final int FlutterError() {
                return byteString.Messages_gKt();
            }

            @Override // androidx.datastore.preferences.protobuf.TextFormatEscaper.ByteSequence
            public final byte ColorUtils(int i) {
                return byteString.FlutterError(i);
            }
        };
        StringBuilder sb = new StringBuilder(byteSequence.FlutterError());
        for (int i = 0; i < byteSequence.FlutterError(); i++) {
            byte bColorUtils = byteSequence.ColorUtils(i);
            if (bColorUtils == 34) {
                sb.append("\\\"");
            } else if (bColorUtils == 39) {
                sb.append("\\'");
            } else if (bColorUtils != 92) {
                switch (bColorUtils) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bColorUtils >= 32 && bColorUtils <= 126) {
                            sb.append((char) bColorUtils);
                        } else {
                            sb.append('\\');
                            sb.append((char) (((bColorUtils >>> 6) & 3) + 48));
                            sb.append((char) (((bColorUtils >>> 3) & 7) + 48));
                            sb.append((char) ((bColorUtils & 7) + 48));
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.TextFormatEscaper$2, reason: invalid class name */
    static final class AnonymousClass2 implements ByteSequence {
        final /* synthetic */ byte[] ColorUtilsCompanion;

        @Override // androidx.datastore.preferences.protobuf.TextFormatEscaper.ByteSequence
        public final int FlutterError() {
            return this.ColorUtilsCompanion.length;
        }

        @Override // androidx.datastore.preferences.protobuf.TextFormatEscaper.ByteSequence
        public final byte ColorUtils(int i) {
            return this.ColorUtilsCompanion[i];
        }
    }

    static String IsEnabledMessage(String str) {
        return ColorUtils(ByteString.ColorUtilsCompanion(str));
    }
}
