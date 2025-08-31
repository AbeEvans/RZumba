package com.rzumba.model;

public class Participant {

	int idParticipant;
	String name;
	String phone;
	String address;
	String block;
	String status;
	int Batch_idBatch;
	
	public Participant() {}
	
	public Participant(String name, String phone, String address, String block, String status, int Batch_idBatch) {
		this.name = name;
		this.phone = phone;
		this.address = address;
		this.block = block;
		this.status = status;
		this.Batch_idBatch = Batch_idBatch;
	}

	public int getIdParticipant() {
		return idParticipant;
	}

	public void setIdParticipant(int idParticipant) {
		this.idParticipant = idParticipant;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getBlock() {
		return block;
	}

	public void setBlock(String block) {
		this.block = block;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public int getBatch_idBatch() {
		return Batch_idBatch;
	}

	public void setBatch_idBatch(int batch_idBatch) {
		Batch_idBatch = batch_idBatch;
	}
	
	@Override
    public String toString() {
        return String.format(
                "Participant [idParticipant=%s, name=%s, phone=%s, address=%s, block=%s, status=%s, Batch_idBatch=%s]",
                idParticipant, name, phone, address, block, status, Batch_idBatch);
    }
	
}
