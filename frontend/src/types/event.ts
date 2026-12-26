// @ts-ignore
export enum EventStatus {
    Upcoming,
    Ongoing,
    Finished
}

// @ts-ignore
export enum MetaEventType{
    PHOTOSHOOT,
    VIDEO_EDITING,
}

export interface AddressType {
    city: string;
    district: string;
    state: string;
    pinCode: number;
}
export interface EventType {
    id: number
    name: string;
    description: string;
    username: string;
    logoPath: string;
    totalMembers: number;
    isLaunched: boolean;
    venue: AddressType;
    timing: Date;
    status: "Upcoming" |
    "Ongoing" |
    "Finished"
    createdAt: Date;
    launchedAt: Date;
}

export interface UserEvent{
    id:number;
    mobileNumber:number;
    token:string;
    isVerified:boolean;
    Otp:number;
    joinedAt:Date;
    username:string;
    feastId:number;
}