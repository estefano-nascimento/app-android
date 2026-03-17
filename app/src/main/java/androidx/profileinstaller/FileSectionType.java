package androidx.profileinstaller;

/* JADX INFO: loaded from: classes6.dex */
enum FileSectionType {
    DEX_FILES(0),
    EXTRA_DESCRIPTORS(1),
    CLASSES(2),
    METHODS(3),
    AGGREGATION_COUNT(4);

    final long ToggleMessageCompanion;

    FileSectionType(long j) {
        this.ToggleMessageCompanion = j;
    }
}
