import React from "react";

export interface ErrorMessage{
    message: string
}
const Error = (props: ErrorMessage) => {
    return (
        <div className="col s6 offset-s3 card-panel red lighten-1 center">
            <p className="white-text">{props.message}</p>
        </div>
    )
};

export default Error;
