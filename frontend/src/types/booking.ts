import type { AddressType, MetaEventType } from "./event";

export interface Booking{
    id:number
    mobileNumber:number;
    heldOn:Date;
    address:AddressType;
    username:string;
    isAccepted:boolean;
    price:number;
    eventType:MetaEventType;
    createdAt:Date;
    acceptedAt:Date;
}