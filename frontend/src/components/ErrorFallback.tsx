import { AlertTriangle, RefreshCw, Home } from "lucide-react";
import { Button } from "./ui/button";
import { Link } from "react-router";
import { isFetchBaseQueryError } from "@/utils/is-fetch-error";

type ErrorFallbackProps = {
    error:any
    onRetry?: () => void;
};

export default function ErrorFallback({
  error,
  onRetry,
}: ErrorFallbackProps) {
    let message="something went wrong"
    if (isFetchBaseQueryError(error)){
        if ("error" in error) {
            message=error.error
        }else if(
            typeof error.data==="object"&&error.data!==null&&"message" in error.data&&typeof error.data.message==="string"
        ){
            message=error.data.message
        }else if(typeof error.status==="number"){
            message=`Request failed with ${error.status}`
        }
    }
    return (
        <div className="flex min-h-[60vh] items-center justify-center px-4">
        <div className="w-full max-w-md rounded-2xl border-2 border-border/50 bg-card p-6 text-center shadow-xl">

            {/* Icon */}
            <div className="mx-auto mb-4 flex h-14 w-14 items-center justify-center rounded-full bg-destructive text-destructive-foreground">
            <AlertTriangle size={28} />
            </div>

            {/* Title */}
            <h2 className="mb-2 text-lg font-semibold text-foreground">
            Oops! Error
            </h2>

            {/* Message */}
            <p className="mb-5 text-sm text-muted-foreground">
            {message}
            </p>

            {/* Actions */}
            <div className="flex justify-center items-center gap-3">
            {onRetry && (
                <Button
                onClick={onRetry}
                className=""
                >
                <RefreshCw size={14} />
                Retry
                </Button>
            )}

            <Link
                to="/"
                className="flex items-center gap-1 rounded-xl border px-3 py-2 text-sm"
            >
                <Home size={14} />
                Home
            </Link>
            </div>

        </div>
        </div>
    );
}