import React from "react";

export interface SuccessMessage{
    message: string
}
const Success = (props: SuccessMessage) => {
    return (
        <div className="col s6 offset-s3 card-panel green darken-1 center">
            <p className="white-text">{props.message}</p>
        </div>
    )
};

export default Success;
