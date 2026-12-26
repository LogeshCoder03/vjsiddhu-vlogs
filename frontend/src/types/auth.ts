export interface LoginType{
    username:string,
    password:string
}

export interface Authority{
    authority:string
}

export interface CurrentUser{
    username:string
    roles:Authority[]
}

// @ts-ignore
export enum Roles{
    USER,
    ADMIN,
    SUPERUSER
}

export interface UserType{
    id:number;
    username:string;
    email:string;
    password:string;
    joinedAt:Date;
    isActive:boolean
    role:Roles[];
}
export interface Role{
    id:number;
    role:Roles;
}