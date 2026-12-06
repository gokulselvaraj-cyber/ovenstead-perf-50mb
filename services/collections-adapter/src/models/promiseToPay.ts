export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface PromiseToPay {
  id: string;
  branchCode: string;
  reasonCode: string;
  approvedBy?: string;
  amount: number;
  limitAmount: number;
  effectiveDate?: string;
  dueDate: string;
  createdAt: string;
  accountId?: string;
  attempts: number;
  updatedAt: string;
  term?: number;
  reference: string;
  priority: number;
  active?: boolean;
  riskBand: string;
  feeAmount: number;
  channel?: string;
  productCode: string;
  score: number;
  status?: string;
  customerId: string;
  note: string;
  currency?: string;
  expiryDate: string;
  region: string;
  ratePercent?: number;
  externalId: string;
}
