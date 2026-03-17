package androidx.media;

import androidx.versionedparcelable.VersionedParcelable;

/* JADX INFO: loaded from: classes6.dex */
public interface AudioAttributesImpl extends VersionedParcelable {

    public interface Builder {
        Builder ColorUtils(int i);

        Builder ColorUtilsCompanion(int i);

        Builder FlutterError(int i);

        Builder IsEnabledMessageCompanion(int i);

        AudioAttributesImpl IsEnabledMessageCompanion();
    }

    Object ColorUtils();

    int ColorUtilsCompanion();
}
