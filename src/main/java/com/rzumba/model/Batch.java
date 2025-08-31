package com.rzumba.model;

public class Batch {

	int idBatch;
	String block;
	String status;
	
	public Batch() {}
	
	public Batch(String block, String status) {
		this.block = block;
		this.status = status;
	}

	public int getIdBatch() {
		return idBatch;
	}

	public void setIdBatch(int idBatch) {
		this.idBatch = idBatch;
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
	
	
	
}
