class Batch {
    private int batchNumber;
    private int status;

    public Batch(int batchNumber, int status) {
        this.batchNumber = batchNumber;
        this.status = status;
    }

    public int getBatchNumber() { return batchNumber; }
    public void setBatchNumber(int batchNumber) { this.batchNumber = batchNumber; }
    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }
}
