package javax.microedition.rms;

/** Stub chi de javac compile mod; runtime dung RecordStore that cua may/emulator. */
public class RecordStore {
    public static RecordStore openRecordStore(String name, boolean create) throws RecordStoreException {
        return null;
    }

    public int getNumRecords() throws RecordStoreException {
        return 0;
    }

    public byte[] getRecord(int recordId) throws RecordStoreException {
        return null;
    }

    public int addRecord(byte[] data, int offset, int numBytes) throws RecordStoreException {
        return 0;
    }

    public void setRecord(int recordId, byte[] data, int offset, int numBytes) throws RecordStoreException {
    }

    public void closeRecordStore() throws RecordStoreException {
    }
}
