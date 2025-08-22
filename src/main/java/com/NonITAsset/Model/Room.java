/**
 * @Dattatray Bodhale
 */
package com.NonITAsset.Model;


import jakarta.persistence.*;

/**
 * @author lenovo
 *
 */
@Entity
@Table(name="room_mst")
public class Room {


	@Id
	@GeneratedValue
	@Column(name="room_id")
	private int roomId;
	
	@Column(name="room_name")
	private String roomName;
	
	@Column(name="active")
	private int active;

	/**
	 * @return the roomId
	 */
	public int getRoomId() {
		return roomId;
	}

	/**
	 * @param roomId the roomId to set
	 */
	public void setRoomId(int roomId) {
		this.roomId = roomId;
	}

	/**
	 * @return the roomName
	 */
	public String getRoomName() {
		return roomName;
	}

	/**
	 * @param roomName the roomName to set
	 */
	public void setRoomName(String roomName) {
		this.roomName = roomName;
	}

	/**
	 * @return the active
	 */
	public int getActive() {
		return active;
	}

	/**
	 * @param active the active to set
	 */
	public void setActive(int active) {
		this.active = active;
	}
	
	
	
	
}
