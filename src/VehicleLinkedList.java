/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
public class VehicleLinkedList {
  vehicleDoublyNode head ; 
  vehicleDoublyNode tail ; 
  
public VehicleLinkedList(){
head=tail=null;
}

public boolean IsEmpty(){
return head==null;
}
  
public void addtohead(String inum){
if(IsEmpty()){
    head=tail=new vehicleDoublyNode(inum);
}else{
head=head.previous=new vehicleDoublyNode(inum,head,null); 
}
}


public void addToTail(String inum)  {
 if(IsEmpty())   
{
head=tail=new vehicleDoublyNode(inum);
}else{
tail=tail.next=new vehicleDoublyNode(inum,null,tail);
}
}

public void display(){
    if(IsEmpty()){
        System.out.println("Empty List");
    }else{
    System.out.println("Display head to tail");
    vehicleDoublyNode current= head;
    while(current!=null){
        System.out.println(current.vehicleNum+"");
        current=current.next;
    }}
}

public String deletehead(){
    
if(IsEmpty()){
    System.out.println("List is Empty");
}
String temp=head.vehicleNum;
if(IsEmpty()){
    System.out.println("Empty");
}
if(head==tail){
head=tail=null;
}else{
head=head.next;
head.previous=null;
}
return temp;
}


public String DeleteTail(){
if(IsEmpty()){
    System.out.println("Empty List");
    return null;
}
String temp=tail.vehicleNum;
if(tail==head){
tail=head=null;
}else{
tail=tail.previous;
tail.next=null;
}
return temp;
}

public void reverseOder(){
if(IsEmpty()){
    System.out.println("List Empty");
}
vehicleDoublyNode current= tail ;
while(current!=null){
    System.out.println(current.previous+"");
    current=current.previous;
}
}

public void findvehicale(String num){
vehicleDoublyNode current=head ;
while(current!=null){
if(current.vehicleNum.equals(num)){
    System.out.println("Find The Vehicle");
    System.out.println(current.vehicleNum+"");
   return;
    
}else{
current=current.next;
}
 
}  
    System.out.println("Not Found");
}
}
