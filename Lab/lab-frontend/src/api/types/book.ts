import type {AuthorDetails} from "./author.ts";

export interface Book {
    id: number,
    name: string,
    category: string,
    authorId: number,
    state: string,
    availableCopies: number
}

export interface BookDetails {
    id: number,
    name: string,
    category: string,
    author: AuthorDetails,
    state: string,
    availableCopies: number
}

export interface BookFormData {
    name: string,
    category: string,
    authorId: number,
    state: string,
    availableCopies: number
}