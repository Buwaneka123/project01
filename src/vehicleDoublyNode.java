/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
public class vehicleDoublyNode {
  String vehicleNum;
public vehicleDoublyNode next ;
public vehicleDoublyNode previous ;

    public vehicleDoublyNode(String vehicleNum) {
        this.vehicleNum = vehicleNum;
    }

    public vehicleDoublyNode(String vehicleNum, vehicleDoublyNode next, vehicleDoublyNode previous) {
        this.vehicleNum = vehicleNum;
        this.next = next;
        this.previous = previous;
    }
    
    public String getVehicleNum() {
        return vehicleNum;
    }

    

    public vehicleDoublyNode getNext() {
        return next;
    }

    public vehicleDoublyNode getPrevious() {
        return previous;
    }


}
