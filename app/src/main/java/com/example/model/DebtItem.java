package com.example.model;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b'\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B{\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\bHÆ\u0003J\t\u0010+\u001a\u00020\bHÆ\u0003J\t\u0010,\u001a\u00020\u000bHÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010 J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0010HÆ\u0003J\t\u00101\u001a\u00020\u0010HÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010 J\u008a\u0001\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00104J\u0013\u00105\u001a\u00020\u00102\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u000208HÖ\u0001J\t\u00109\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010$R\u0011\u0010\u0011\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010!\u001a\u0004\b&\u0010 ¨\u0006:"}, d2 = {"Lcom/example/model/DebtItem;", "", "id", "", "personName", "", "phone", "amount", "", "remainingAmount", "type", "Lcom/example/model/DebtType;", "dueDate", "timestamp", "notes", "isSettled", "", "hasReminder", "reminderTimeMillis", "<init>", "(JLjava/lang/String;Ljava/lang/String;DDLcom/example/model/DebtType;Ljava/lang/Long;JLjava/lang/String;ZZLjava/lang/Long;)V", "getId", "()J", "getPersonName", "()Ljava/lang/String;", "getPhone", "getAmount", "()D", "getRemainingAmount", "getType", "()Lcom/example/model/DebtType;", "getDueDate", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getTimestamp", "getNotes", "()Z", "getHasReminder", "getReminderTimeMillis", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(JLjava/lang/String;Ljava/lang/String;DDLcom/example/model/DebtType;Ljava/lang/Long;JLjava/lang/String;ZZLjava/lang/Long;)Lcom/example/model/DebtItem;", "equals", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final /* data */ class DebtItem {
    public static final int $stable = 0;
    private final double amount;
    private final Long dueDate;
    private final boolean hasReminder;
    private final long id;
    private final boolean isSettled;
    private final String notes;
    private final String personName;
    private final String phone;
    private final double remainingAmount;
    private final Long reminderTimeMillis;
    private final long timestamp;
    private final DebtType type;

    public DebtItem(long j, String str, String str2, double d, double d2, DebtType debtType, Long l, long j2, String str3, boolean z, boolean z2, Long l2) {
        Intrinsics.checkNotNullParameter(str, "personName");
        Intrinsics.checkNotNullParameter(str2, "phone");
        Intrinsics.checkNotNullParameter(debtType, "type");
        Intrinsics.checkNotNullParameter(str3, "notes");
        this.id = j;
        this.personName = str;
        this.phone = str2;
        this.amount = d;
        this.remainingAmount = d2;
        this.type = debtType;
        this.dueDate = l;
        this.timestamp = j2;
        this.notes = str3;
        this.isSettled = z;
        this.hasReminder = z2;
        this.reminderTimeMillis = l2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ DebtItem(long r21, java.lang.String r23, java.lang.String r24, double r25, double r27, com.example.model.DebtType r29, java.lang.Long r30, long r31, java.lang.String r33, boolean r34, boolean r35, java.lang.Long r36, int r37, kotlin.jvm.internal.DefaultConstructorMarker r38) {
        /*
            r20 = this;
            r0 = r37
            r1 = r0 & 1
            if (r1 == 0) goto La
            r1 = 0
            r4 = r1
            goto Lc
        La:
            r4 = r21
        Lc:
            r1 = r0 & 4
            java.lang.String r2 = ""
            if (r1 == 0) goto L14
            r7 = r2
            goto L16
        L14:
            r7 = r24
        L16:
            r1 = r0 & 64
            r3 = 0
            if (r1 == 0) goto L1d
            r13 = r3
            goto L1f
        L1d:
            r13 = r30
        L1f:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L29
            long r8 = java.lang.System.currentTimeMillis()
            r14 = r8
            goto L2b
        L29:
            r14 = r31
        L2b:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L32
            r16 = r2
            goto L34
        L32:
            r16 = r33
        L34:
            r1 = r0 & 512(0x200, float:7.17E-43)
            r2 = 0
            if (r1 == 0) goto L3c
            r17 = r2
            goto L3e
        L3c:
            r17 = r34
        L3e:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L45
            r18 = r2
            goto L47
        L45:
            r18 = r35
        L47:
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L58
            r19 = r3
            r6 = r23
            r8 = r25
            r10 = r27
            r12 = r29
            r3 = r20
            goto L64
        L58:
            r19 = r36
            r3 = r20
            r6 = r23
            r8 = r25
            r10 = r27
            r12 = r29
        L64:
            r3.<init>(r4, r6, r7, r8, r10, r12, r13, r14, r16, r17, r18, r19)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.model.DebtItem.<init>(long, java.lang.String, java.lang.String, double, double, com.example.model.DebtType, java.lang.Long, long, java.lang.String, boolean, boolean, java.lang.Long, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public static /* synthetic */ DebtItem copy$default(DebtItem debtItem, long j, String str, String str2, double d, double d2, DebtType debtType, Long l, long j2, String str3, boolean z, boolean z2, Long l2, int i, Object obj) {
        long j3 = (i & 1) != 0 ? debtItem.id : j;
        return debtItem.copy(j3, (i & 2) != 0 ? debtItem.personName : str, (i & 4) != 0 ? debtItem.phone : str2, (i & 8) != 0 ? debtItem.amount : d, (i & 16) != 0 ? debtItem.remainingAmount : d2, (i & 32) != 0 ? debtItem.type : debtType, (i & 64) != 0 ? debtItem.dueDate : l, (i & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? debtItem.timestamp : j2, (i & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? debtItem.notes : str3, (i & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? debtItem.isSettled : z, (i & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? debtItem.hasReminder : z2, (i & 2048) != 0 ? debtItem.reminderTimeMillis : l2);
    }

    /* renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getIsSettled() {
        return this.isSettled;
    }

    /* renamed from: component11, reason: from getter */
    public final boolean getHasReminder() {
        return this.hasReminder;
    }

    /* renamed from: component12, reason: from getter */
    public final Long getReminderTimeMillis() {
        return this.reminderTimeMillis;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPersonName() {
        return this.personName;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPhone() {
        return this.phone;
    }

    /* renamed from: component4, reason: from getter */
    public final double getAmount() {
        return this.amount;
    }

    /* renamed from: component5, reason: from getter */
    public final double getRemainingAmount() {
        return this.remainingAmount;
    }

    /* renamed from: component6, reason: from getter */
    public final DebtType getType() {
        return this.type;
    }

    /* renamed from: component7, reason: from getter */
    public final Long getDueDate() {
        return this.dueDate;
    }

    /* renamed from: component8, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* renamed from: component9, reason: from getter */
    public final String getNotes() {
        return this.notes;
    }

    public final DebtItem copy(long id, String personName, String phone, double amount, double remainingAmount, DebtType type, Long dueDate, long timestamp, String notes, boolean isSettled, boolean hasReminder, Long reminderTimeMillis) {
        Intrinsics.checkNotNullParameter(personName, "personName");
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(notes, "notes");
        return new DebtItem(id, personName, phone, amount, remainingAmount, type, dueDate, timestamp, notes, isSettled, hasReminder, reminderTimeMillis);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DebtItem)) {
            return false;
        }
        DebtItem debtItem = (DebtItem) other;
        return this.id == debtItem.id && Intrinsics.areEqual(this.personName, debtItem.personName) && Intrinsics.areEqual(this.phone, debtItem.phone) && Double.compare(this.amount, debtItem.amount) == 0 && Double.compare(this.remainingAmount, debtItem.remainingAmount) == 0 && this.type == debtItem.type && Intrinsics.areEqual(this.dueDate, debtItem.dueDate) && this.timestamp == debtItem.timestamp && Intrinsics.areEqual(this.notes, debtItem.notes) && this.isSettled == debtItem.isSettled && this.hasReminder == debtItem.hasReminder && Intrinsics.areEqual(this.reminderTimeMillis, debtItem.reminderTimeMillis);
    }

    public final double getAmount() {
        return this.amount;
    }

    public final Long getDueDate() {
        return this.dueDate;
    }

    public final boolean getHasReminder() {
        return this.hasReminder;
    }

    public final long getId() {
        return this.id;
    }

    public final String getNotes() {
        return this.notes;
    }

    public final String getPersonName() {
        return this.personName;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final double getRemainingAmount() {
        return this.remainingAmount;
    }

    public final Long getReminderTimeMillis() {
        return this.reminderTimeMillis;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final DebtType getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode = Long.hashCode(this.id);
        int hashCode2 = this.personName.hashCode();
        int hashCode3 = this.phone.hashCode();
        int hashCode4 = Double.hashCode(this.amount);
        int hashCode5 = Double.hashCode(this.remainingAmount);
        int hashCode6 = this.type.hashCode();
        int hashCode7 = this.dueDate == null ? 0 : this.dueDate.hashCode();
        int hashCode8 = Long.hashCode(this.timestamp);
        int hashCode9 = this.notes.hashCode();
        int hashCode10 = Boolean.hashCode(this.isSettled);
        return (((((((((((((((((((((hashCode * 31) + hashCode2) * 31) + hashCode3) * 31) + hashCode4) * 31) + hashCode5) * 31) + hashCode6) * 31) + hashCode7) * 31) + hashCode8) * 31) + hashCode9) * 31) + hashCode10) * 31) + Boolean.hashCode(this.hasReminder)) * 31) + (this.reminderTimeMillis != null ? this.reminderTimeMillis.hashCode() : 0);
    }

    public final boolean isSettled() {
        return this.isSettled;
    }

    public String toString() {
        return "DebtItem(id=" + this.id + ", personName=" + this.personName + ", phone=" + this.phone + ", amount=" + this.amount + ", remainingAmount=" + this.remainingAmount + ", type=" + this.type + ", dueDate=" + this.dueDate + ", timestamp=" + this.timestamp + ", notes=" + this.notes + ", isSettled=" + this.isSettled + ", hasReminder=" + this.hasReminder + ", reminderTimeMillis=" + this.reminderTimeMillis + ")";
    }
}
