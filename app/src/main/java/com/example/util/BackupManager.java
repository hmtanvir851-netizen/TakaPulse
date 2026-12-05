package com.example.util;

import android.content.Context;
import android.net.Uri;
import androidx.core.content.FileProvider;
import com.example.data.local.AccountEntity;
import com.example.data.local.BudgetEntity;
import com.example.data.local.CategoryEntity;
import com.example.data.local.DebtEntity;
import com.example.data.local.RecurringTransactionEntity;
import com.example.data.local.TransactionEntity;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jb\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\tJ\u001b\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0018\u001a\u00020\u0005¢\u0006\u0004\b\u0019\u0010\u001aJ\u001e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u0018\u001a\u00020\u0005J\u0016\u0010!\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 J\"\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020$0#2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u0005J\u0016\u0010%\u001a\u00020$2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u0005J\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\t2\u0006\u0010\u001d\u001a\u00020\u001e¨\u0006("}, d2 = {"Lcom/example/util/BackupManager;", "", "<init>", "()V", "generateBackupJson", "", "metadata", "Lcom/example/util/BackupMetadata;", "accounts", "", "Lcom/example/data/local/AccountEntity;", "categories", "Lcom/example/data/local/CategoryEntity;", "transactions", "Lcom/example/data/local/TransactionEntity;", "budgets", "Lcom/example/data/local/BudgetEntity;", "debts", "Lcom/example/data/local/DebtEntity;", "recurringTransactions", "Lcom/example/data/local/RecurringTransactionEntity;", "parseBackupJson", "Lkotlin/Result;", "Lcom/example/util/BackupDataBundle;", "jsonString", "parseBackupJson-IoAF18A", "(Ljava/lang/String;)Ljava/lang/Object;", "writeJsonToUri", "", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "readJsonFromUri", "prepareShareFile", "Lkotlin/Pair;", "Ljava/io/File;", "saveLocalSnapshot", "listLocalSnapshots", "Lcom/example/util/LocalSnapshotItem;", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class BackupManager {
    public static final int $stable = 0;
    public static final BackupManager INSTANCE = new BackupManager();

    private BackupManager() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final boolean listLocalSnapshots$lambda$20(File file) {
        Intrinsics.checkNotNull(file);
        return Intrinsics.areEqual(FilesKt.getExtension(file), "json");
    }

    public final String generateBackupJson(BackupMetadata metadata, List<AccountEntity> accounts, List<CategoryEntity> categories, List<TransactionEntity> transactions, List<BudgetEntity> budgets, List<DebtEntity> debts, List<RecurringTransactionEntity> recurringTransactions) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(accounts, "accounts");
        Intrinsics.checkNotNullParameter(categories, "categories");
        Intrinsics.checkNotNullParameter(transactions, "transactions");
        String str3 = "budgets";
        Intrinsics.checkNotNullParameter(budgets, "budgets");
        String str4 = "debts";
        Intrinsics.checkNotNullParameter(debts, "debts");
        String str5 = "recurringTransactions";
        Intrinsics.checkNotNullParameter(recurringTransactions, "recurringTransactions");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("version", metadata.getVersion());
        jSONObject2.put("appName", metadata.getAppName());
        jSONObject2.put("exportedAt", metadata.getExportedAt());
        jSONObject2.put("exportedAtFormatted", metadata.getExportedAtFormatted());
        jSONObject2.put("userName", metadata.getUserName());
        jSONObject2.put("userEmail", metadata.getUserEmail());
        jSONObject2.put("currencyCode", metadata.getCurrencyCode());
        jSONObject.put("metadata", jSONObject2);
        JSONArray jSONArray = new JSONArray();
        Iterator it = accounts.iterator();
        while (true) {
            Iterator it2 = it;
            if (!it.hasNext()) {
                break;
            }
            AccountEntity accountEntity = (AccountEntity) it2.next();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("id", accountEntity.getId());
            jSONObject3.put("name", accountEntity.getName());
            jSONObject3.put("type", accountEntity.getType());
            jSONObject3.put("balance", accountEntity.getBalance());
            jSONObject3.put("iconName", accountEntity.getIconName());
            jSONObject3.put("colorHex", accountEntity.getColorHex());
            jSONObject3.put("isDefault", accountEntity.isDefault());
            jSONObject3.put("accountNumber", accountEntity.getAccountNumber());
            jSONArray.put(jSONObject3);
            it = it2;
        }
        jSONObject.put("accounts", jSONArray);
        JSONArray jSONArray2 = new JSONArray();
        for (Iterator it3 = categories.iterator(); it3.hasNext(); it3 = it3) {
            CategoryEntity categoryEntity = (CategoryEntity) it3.next();
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("id", categoryEntity.getId());
            jSONObject4.put("name", categoryEntity.getName());
            jSONObject4.put("nameBn", categoryEntity.getNameBn());
            jSONObject4.put("type", categoryEntity.getType());
            jSONObject4.put("iconName", categoryEntity.getIconName());
            jSONObject4.put("colorHex", categoryEntity.getColorHex());
            jSONObject4.put("isCustom", categoryEntity.isCustom());
            jSONArray2.put(jSONObject4);
        }
        jSONObject.put("categories", jSONArray2);
        JSONArray jSONArray3 = new JSONArray();
        Iterator it4 = transactions.iterator();
        while (true) {
            str = "note";
            Iterator it5 = it4;
            str2 = "categoryName";
            if (!it4.hasNext()) {
                break;
            }
            TransactionEntity transactionEntity = (TransactionEntity) it5.next();
            String str6 = str5;
            JSONObject jSONObject5 = new JSONObject();
            String str7 = str3;
            String str8 = str4;
            jSONObject5.put("id", transactionEntity.getId());
            jSONObject5.put("title", transactionEntity.getTitle());
            jSONObject5.put("amount", transactionEntity.getAmount());
            jSONObject5.put("type", transactionEntity.getType());
            jSONObject5.put("categoryId", transactionEntity.getCategoryId());
            jSONObject5.put("categoryName", transactionEntity.getCategoryName());
            jSONObject5.put("accountId", transactionEntity.getAccountId());
            jSONObject5.put("accountName", transactionEntity.getAccountName());
            if (transactionEntity.getToAccountId() != null) {
                jSONObject5.put("toAccountId", transactionEntity.getToAccountId().longValue());
            }
            if (transactionEntity.getToAccountName() != null) {
                jSONObject5.put("toAccountName", transactionEntity.getToAccountName());
            }
            jSONObject5.put("timestamp", transactionEntity.getTimestamp());
            jSONObject5.put("note", transactionEntity.getNote());
            jSONObject5.put("isAiGenerated", transactionEntity.isAiGenerated());
            jSONArray3.put(jSONObject5);
            it4 = it5;
            str5 = str6;
            str3 = str7;
            str4 = str8;
        }
        String str9 = str3;
        String str10 = str4;
        String str11 = str5;
        jSONObject.put("transactions", jSONArray3);
        JSONArray jSONArray4 = new JSONArray();
        Iterator it6 = budgets.iterator();
        while (it6.hasNext()) {
            BudgetEntity budgetEntity = (BudgetEntity) it6.next();
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("id", budgetEntity.getId());
            jSONObject6.put("categoryId", budgetEntity.getCategoryId());
            jSONObject6.put(str2, budgetEntity.getCategoryName());
            jSONObject6.put("monthlyLimit", budgetEntity.getMonthlyLimit());
            jSONObject6.put("monthYear", budgetEntity.getMonthYear());
            jSONArray4.put(jSONObject6);
            it6 = it6;
            str2 = str2;
            str = str;
        }
        String str12 = str2;
        String str13 = str;
        jSONObject.put(str9, jSONArray4);
        JSONArray jSONArray5 = new JSONArray();
        for (DebtEntity debtEntity : debts) {
            JSONObject jSONObject7 = new JSONObject();
            jSONObject7.put("id", debtEntity.getId());
            jSONObject7.put("personName", debtEntity.getPersonName());
            jSONObject7.put("phone", debtEntity.getPhone());
            jSONObject7.put("amount", debtEntity.getAmount());
            jSONObject7.put("remainingAmount", debtEntity.getRemainingAmount());
            jSONObject7.put("type", debtEntity.getType());
            if (debtEntity.getDueDate() != null) {
                jSONObject7.put("dueDate", debtEntity.getDueDate().longValue());
            }
            jSONObject7.put("timestamp", debtEntity.getTimestamp());
            jSONObject7.put("notes", debtEntity.getNotes());
            jSONObject7.put("isSettled", debtEntity.isSettled());
            jSONArray5.put(jSONObject7);
        }
        jSONObject.put(str10, jSONArray5);
        JSONArray jSONArray6 = new JSONArray();
        for (RecurringTransactionEntity recurringTransactionEntity : recurringTransactions) {
            JSONObject jSONObject8 = new JSONObject();
            jSONObject8.put("id", recurringTransactionEntity.getId());
            jSONObject8.put("title", recurringTransactionEntity.getTitle());
            jSONObject8.put("amount", recurringTransactionEntity.getAmount());
            jSONObject8.put("type", recurringTransactionEntity.getType());
            jSONObject8.put("categoryId", recurringTransactionEntity.getCategoryId());
            String str14 = str12;
            jSONObject8.put(str14, recurringTransactionEntity.getCategoryName());
            jSONObject8.put("accountId", recurringTransactionEntity.getAccountId());
            jSONObject8.put("accountName", recurringTransactionEntity.getAccountName());
            jSONObject8.put("frequency", recurringTransactionEntity.getFrequency());
            jSONObject8.put("intervalDays", recurringTransactionEntity.getIntervalDays());
            jSONObject8.put("dayOfMonth", recurringTransactionEntity.getDayOfMonth());
            jSONObject8.put("startDate", recurringTransactionEntity.getStartDate());
            jSONObject8.put("nextDueDate", recurringTransactionEntity.getNextDueDate());
            if (recurringTransactionEntity.getLastProcessedDate() != null) {
                jSONObject8.put("lastProcessedDate", recurringTransactionEntity.getLastProcessedDate().longValue());
            }
            jSONObject8.put("autoDeduct", recurringTransactionEntity.getAutoDeduct());
            jSONObject8.put("isActive", recurringTransactionEntity.isActive());
            jSONObject8.put(str13, recurringTransactionEntity.getNote());
            jSONObject8.put("totalOccurrencesProcessed", recurringTransactionEntity.getTotalOccurrencesProcessed());
            jSONArray6.put(jSONObject8);
            str12 = str14;
        }
        jSONObject.put(str11, jSONArray6);
        String jSONObject9 = jSONObject.toString(2);
        Intrinsics.checkNotNullExpressionValue(jSONObject9, "toString(...)");
        return jSONObject9;
    }

    public final List<LocalSnapshotItem> listLocalSnapshots(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File file = new File(context.getFilesDir(), "backups");
        if (!file.exists()) {
            return CollectionsKt.emptyList();
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd MMM, yyyy hh:mm a", Locale.getDefault());
        File[] listFiles = file.listFiles(new FileFilter() { // from class: com.example.util.BackupManager$$ExternalSyntheticLambda0
            @Override // java.io.FileFilter
            public final boolean accept(File file2) {
                return BackupManager.listLocalSnapshots$lambda$20(file2);
            }
        });
        if (listFiles != null) {
            ArrayList arrayList = new ArrayList(listFiles.length);
            for (File file2 : listFiles) {
                Intrinsics.checkNotNull(file2);
                String name = file2.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                long length = file2.length();
                long lastModified = file2.lastModified();
                String format = simpleDateFormat.format(new Date(file2.lastModified()));
                Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                arrayList.add(new LocalSnapshotItem(file2, name, length, lastModified, format));
            }
            List<LocalSnapshotItem> sortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.example.util.BackupManager$listLocalSnapshots$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Long.valueOf(((LocalSnapshotItem) t2).getLastModified()), Long.valueOf(((LocalSnapshotItem) t).getLastModified()));
                }
            });
            if (sortedWith != null) {
                return sortedWith;
            }
        }
        return CollectionsKt.emptyList();
    }

    /* renamed from: parseBackupJson-IoAF18A, reason: not valid java name */
    public final Object m86parseBackupJsonIoAF18A(String jsonString) {
        BackupMetadata backupMetadata;
        BackupMetadata backupMetadata2;
        String str;
        String str2;
        String str3;
        String str4;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str5;
        JSONObject jSONObject;
        String str6;
        ArrayList arrayList3;
        String str7;
        String str8 = "lastProcessedDate";
        String str9 = "dueDate";
        String str10 = "toAccountName";
        String str11 = "toAccountId";
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        try {
            Result.Companion companion = Result.Companion;
            BackupManager backupManager = this;
            JSONObject jSONObject2 = new JSONObject(jsonString);
            JSONObject optJSONObject = jSONObject2.optJSONObject("metadata");
            String str12 = "";
            if (optJSONObject != null) {
                int optInt = optJSONObject.optInt("version", 1);
                String optString = optJSONObject.optString("appName", "TakaPulse");
                Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
                long optLong = optJSONObject.optLong("exportedAt", System.currentTimeMillis());
                String optString2 = optJSONObject.optString("exportedAtFormatted", "");
                Intrinsics.checkNotNullExpressionValue(optString2, "optString(...)");
                String optString3 = optJSONObject.optString("userName", "");
                Intrinsics.checkNotNullExpressionValue(optString3, "optString(...)");
                String optString4 = optJSONObject.optString("userEmail", "");
                Intrinsics.checkNotNullExpressionValue(optString4, "optString(...)");
                String optString5 = optJSONObject.optString("currencyCode", "BDT");
                Intrinsics.checkNotNullExpressionValue(optString5, "optString(...)");
                backupMetadata = new BackupMetadata(optInt, optString, optLong, optString2, optString3, optString4, optString5);
            } else {
                backupMetadata = new BackupMetadata(0, null, 0L, null, null, null, null, 127, null);
            }
            ArrayList arrayList4 = new ArrayList();
            JSONArray optJSONArray = jSONObject2.optJSONArray("accounts");
            if (optJSONArray == null) {
                optJSONArray = new JSONArray();
            }
            int length = optJSONArray.length();
            int i = 0;
            while (true) {
                backupMetadata2 = backupMetadata;
                str = str8;
                str2 = str9;
                str3 = "id";
                if (i >= length) {
                    break;
                }
                JSONObject jSONObject3 = optJSONArray.getJSONObject(i);
                String str13 = str10;
                long optLong2 = jSONObject3.optLong("id", 0L);
                String string = jSONObject3.getString("name");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String optString6 = jSONObject3.optString("type", "CASH");
                Intrinsics.checkNotNullExpressionValue(optString6, "optString(...)");
                JSONArray jSONArray = optJSONArray;
                double optDouble = jSONObject3.optDouble("balance", 0.0d);
                String optString7 = jSONObject3.optString("iconName", "account_balance_wallet");
                Intrinsics.checkNotNullExpressionValue(optString7, "optString(...)");
                String optString8 = jSONObject3.optString("colorHex", "#006C4C");
                Intrinsics.checkNotNullExpressionValue(optString8, "optString(...)");
                boolean optBoolean = jSONObject3.optBoolean("isDefault", false);
                String optString9 = jSONObject3.optString("accountNumber", "");
                Intrinsics.checkNotNullExpressionValue(optString9, "optString(...)");
                arrayList4.add(new AccountEntity(optLong2, string, optString6, optDouble, optString7, optString8, optBoolean, optString9));
                i++;
                backupMetadata = backupMetadata2;
                str8 = str;
                str9 = str2;
                optJSONArray = jSONArray;
                str10 = str13;
                str11 = str11;
            }
            String str14 = str10;
            String str15 = str11;
            ArrayList arrayList5 = new ArrayList();
            JSONArray optJSONArray2 = jSONObject2.optJSONArray("categories");
            if (optJSONArray2 == null) {
                optJSONArray2 = new JSONArray();
            }
            int length2 = optJSONArray2.length();
            int i2 = 0;
            while (i2 < length2) {
                JSONObject jSONObject4 = optJSONArray2.getJSONObject(i2);
                JSONArray jSONArray2 = optJSONArray2;
                int i3 = length2;
                long optLong3 = jSONObject4.optLong("id", 0L);
                String string2 = jSONObject4.getString("name");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String optString10 = jSONObject4.optString("nameBn", jSONObject4.optString("name"));
                Intrinsics.checkNotNullExpressionValue(optString10, "optString(...)");
                String optString11 = jSONObject4.optString("type", "EXPENSE");
                Intrinsics.checkNotNullExpressionValue(optString11, "optString(...)");
                String optString12 = jSONObject4.optString("iconName", "category");
                Intrinsics.checkNotNullExpressionValue(optString12, "optString(...)");
                String optString13 = jSONObject4.optString("colorHex", "#E63946");
                Intrinsics.checkNotNullExpressionValue(optString13, "optString(...)");
                arrayList5.add(new CategoryEntity(optLong3, string2, optString10, optString11, optString12, optString13, jSONObject4.optBoolean("isCustom", false)));
                i2++;
                optJSONArray2 = jSONArray2;
                length2 = i3;
            }
            ArrayList arrayList6 = new ArrayList();
            JSONArray optJSONArray3 = jSONObject2.optJSONArray("transactions");
            if (optJSONArray3 == null) {
                optJSONArray3 = new JSONArray();
            }
            int length3 = optJSONArray3.length();
            int i4 = 0;
            while (true) {
                str4 = "timestamp";
                arrayList = arrayList5;
                arrayList2 = arrayList4;
                str5 = "title";
                jSONObject = jSONObject2;
                str6 = "categoryId";
                arrayList3 = arrayList6;
                str7 = str12;
                String str16 = null;
                if (i4 >= length3) {
                    break;
                }
                JSONObject jSONObject5 = optJSONArray3.getJSONObject(i4);
                JSONArray jSONArray3 = optJSONArray3;
                int i5 = length3;
                long optLong4 = jSONObject5.optLong("id", 0L);
                String string3 = jSONObject5.getString("title");
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                double d = jSONObject5.getDouble("amount");
                String optString14 = jSONObject5.optString("type", "EXPENSE");
                Intrinsics.checkNotNullExpressionValue(optString14, "optString(...)");
                long optLong5 = jSONObject5.optLong("categoryId", 1L);
                String optString15 = jSONObject5.optString("categoryName", "General");
                Intrinsics.checkNotNullExpressionValue(optString15, "optString(...)");
                long optLong6 = jSONObject5.optLong("accountId", 1L);
                String optString16 = jSONObject5.optString("accountName", "Cash");
                Intrinsics.checkNotNullExpressionValue(optString16, "optString(...)");
                String str17 = str15;
                Long valueOf = (!jSONObject5.has(str17) || jSONObject5.isNull(str17)) ? null : Long.valueOf(jSONObject5.getLong(str17));
                String str18 = str14;
                if (jSONObject5.has(str18) && !jSONObject5.isNull(str18)) {
                    str16 = jSONObject5.getString(str18);
                }
                str15 = str17;
                str14 = str18;
                long optLong7 = jSONObject5.optLong("timestamp", System.currentTimeMillis());
                String optString17 = jSONObject5.optString("note", str7);
                Intrinsics.checkNotNullExpressionValue(optString17, "optString(...)");
                arrayList3.add(new TransactionEntity(optLong4, string3, d, optString14, optLong5, optString15, optLong6, optString16, valueOf, str16, optLong7, optString17, jSONObject5.optBoolean("isAiGenerated", false)));
                i4++;
                str12 = str7;
                optJSONArray3 = jSONArray3;
                arrayList5 = arrayList;
                arrayList4 = arrayList2;
                jSONObject2 = jSONObject;
                length3 = i5;
                arrayList6 = arrayList3;
            }
            String str19 = "categoryName";
            ArrayList arrayList7 = new ArrayList();
            String str20 = "Cash";
            JSONArray optJSONArray4 = jSONObject.optJSONArray("budgets");
            if (optJSONArray4 == null) {
                optJSONArray4 = new JSONArray();
            }
            String str21 = "accountName";
            int length4 = optJSONArray4.length();
            String str22 = "accountId";
            int i6 = 0;
            while (i6 < length4) {
                int i7 = length4;
                JSONObject jSONObject6 = optJSONArray4.getJSONObject(i6);
                String str23 = str5;
                JSONArray jSONArray4 = optJSONArray4;
                long optLong8 = jSONObject6.optLong("id", 0L);
                long optLong9 = jSONObject6.optLong("categoryId", 1L);
                String optString18 = jSONObject6.optString(str19, "Category");
                Intrinsics.checkNotNullExpressionValue(optString18, "optString(...)");
                double d2 = jSONObject6.getDouble("monthlyLimit");
                String optString19 = jSONObject6.optString("monthYear", str7);
                Intrinsics.checkNotNullExpressionValue(optString19, "optString(...)");
                arrayList7.add(new BudgetEntity(optLong8, optLong9, optString18, d2, optString19));
                i6++;
                length4 = i7;
                str5 = str23;
                optJSONArray4 = jSONArray4;
            }
            String str24 = str5;
            ArrayList arrayList8 = new ArrayList();
            JSONArray optJSONArray5 = jSONObject.optJSONArray("debts");
            if (optJSONArray5 == null) {
                optJSONArray5 = new JSONArray();
            }
            int length5 = optJSONArray5.length();
            int i8 = 0;
            while (i8 < length5) {
                int i9 = length5;
                JSONObject jSONObject7 = optJSONArray5.getJSONObject(i8);
                ArrayList arrayList9 = arrayList7;
                int i10 = i8;
                long optLong10 = jSONObject7.optLong("id", 0L);
                String string4 = jSONObject7.getString("personName");
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                String optString20 = jSONObject7.optString("phone", str7);
                Intrinsics.checkNotNullExpressionValue(optString20, "optString(...)");
                double d3 = jSONObject7.getDouble("amount");
                JSONArray jSONArray5 = optJSONArray5;
                double optDouble2 = jSONObject7.optDouble("remainingAmount", jSONObject7.getDouble("amount"));
                String optString21 = jSONObject7.optString("type", "LENT_TO_RECEIVE");
                Intrinsics.checkNotNullExpressionValue(optString21, "optString(...)");
                String str25 = str2;
                Long valueOf2 = (!jSONObject7.has(str25) || jSONObject7.isNull(str25)) ? null : Long.valueOf(jSONObject7.getLong(str25));
                str2 = str25;
                long optLong11 = jSONObject7.optLong(str4, System.currentTimeMillis());
                String optString22 = jSONObject7.optString("notes", str7);
                Intrinsics.checkNotNullExpressionValue(optString22, "optString(...)");
                arrayList8.add(new DebtEntity(optLong10, string4, optString20, d3, optDouble2, optString21, valueOf2, optLong11, optString22, jSONObject7.optBoolean("isSettled", false), false, null, 3072, null));
                i8 = i10 + 1;
                length5 = i9;
                arrayList7 = arrayList9;
                optJSONArray5 = jSONArray5;
                str4 = str4;
            }
            ArrayList arrayList10 = arrayList7;
            ArrayList arrayList11 = new ArrayList();
            JSONArray optJSONArray6 = jSONObject.optJSONArray("recurringTransactions");
            if (optJSONArray6 == null) {
                optJSONArray6 = new JSONArray();
            }
            int length6 = optJSONArray6.length();
            int i11 = 0;
            while (i11 < length6) {
                JSONObject jSONObject8 = optJSONArray6.getJSONObject(i11);
                int i12 = length6;
                int i13 = i11;
                long optLong12 = jSONObject8.optLong(str3, 0L);
                String str26 = str24;
                String string5 = jSONObject8.getString(str26);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                double d4 = jSONObject8.getDouble("amount");
                ArrayList arrayList12 = arrayList8;
                String optString23 = jSONObject8.optString("type", "EXPENSE");
                Intrinsics.checkNotNullExpressionValue(optString23, "optString(...)");
                String str27 = str3;
                long optLong13 = jSONObject8.optLong(str6, 1L);
                String optString24 = jSONObject8.optString(str19, "Utility Bills");
                Intrinsics.checkNotNullExpressionValue(optString24, "optString(...)");
                String str28 = str19;
                String str29 = str22;
                String str30 = str6;
                long optLong14 = jSONObject8.optLong(str29, 1L);
                String str31 = str21;
                String str32 = str20;
                String optString25 = jSONObject8.optString(str31, str32);
                Intrinsics.checkNotNullExpressionValue(optString25, "optString(...)");
                String optString26 = jSONObject8.optString("frequency", "MONTHLY");
                Intrinsics.checkNotNullExpressionValue(optString26, "optString(...)");
                int optInt2 = jSONObject8.optInt("intervalDays", 30);
                int optInt3 = jSONObject8.optInt("dayOfMonth", 1);
                JSONArray jSONArray6 = optJSONArray6;
                long optLong15 = jSONObject8.optLong("startDate", System.currentTimeMillis());
                long optLong16 = jSONObject8.optLong("nextDueDate", System.currentTimeMillis());
                String str33 = str;
                Long valueOf3 = (!jSONObject8.has(str33) || jSONObject8.isNull(str33)) ? null : Long.valueOf(jSONObject8.getLong(str33));
                boolean optBoolean2 = jSONObject8.optBoolean("autoDeduct", true);
                boolean optBoolean3 = jSONObject8.optBoolean("isActive", true);
                String optString27 = jSONObject8.optString("note", str7);
                Intrinsics.checkNotNullExpressionValue(optString27, "optString(...)");
                str = str33;
                arrayList11.add(new RecurringTransactionEntity(optLong12, string5, d4, optString23, optLong13, optString24, optLong14, optString25, optString26, optInt2, optInt3, optLong15, optLong16, valueOf3, optBoolean2, optBoolean3, optString27, jSONObject8.optInt("totalOccurrencesProcessed", 0)));
                i11 = i13 + 1;
                str21 = str31;
                str6 = str30;
                str22 = str29;
                str24 = str26;
                length6 = i12;
                optJSONArray6 = jSONArray6;
                arrayList8 = arrayList12;
                str3 = str27;
                str20 = str32;
                str19 = str28;
            }
            return Result.constructor-impl(new BackupDataBundle(backupMetadata2, arrayList2, arrayList, arrayList3, arrayList10, arrayList8, arrayList11));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    public final Pair<Uri, File> prepareShareFile(Context context, String jsonString) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        File file = new File(context.getCacheDir(), "backups");
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, "TakaPulse_Backup_" + new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(new Date()) + ".json");
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        try {
            FileOutputStream fileOutputStream2 = fileOutputStream;
            byte[] bytes = jsonString.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            fileOutputStream2.write(bytes);
            fileOutputStream2.flush();
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
            return new Pair<>(FileProvider.getUriForFile(context, context.getPackageName() + ".fileprovider", file2), file2);
        } finally {
        }
    }

    public final String readJsonFromUri(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        InputStream openInputStream = context.getContentResolver().openInputStream(uri);
        if (openInputStream == null) {
            throw new IllegalStateException("Cannot open input stream for URI: " + uri);
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(openInputStream, Charsets.UTF_8));
        try {
            String readText = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, (Throwable) null);
            return readText;
        } finally {
        }
    }

    public final File saveLocalSnapshot(Context context, String jsonString) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        File file = new File(context.getFilesDir(), "backups");
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, "TakaPulse_Snapshot_" + new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(new Date()) + ".json");
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        try {
            FileOutputStream fileOutputStream2 = fileOutputStream;
            byte[] bytes = jsonString.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            fileOutputStream2.write(bytes);
            fileOutputStream2.flush();
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
            return file2;
        } finally {
        }
    }

    public final boolean writeJsonToUri(Context context, Uri uri, String jsonString) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        try {
            OutputStream openOutputStream = context.getContentResolver().openOutputStream(uri, "wt");
            if (openOutputStream != null) {
                OutputStream outputStream = openOutputStream;
                try {
                    OutputStream outputStream2 = outputStream;
                    byte[] bytes = jsonString.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    outputStream2.write(bytes);
                    outputStream2.flush();
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(outputStream, (Throwable) null);
                } finally {
                }
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
