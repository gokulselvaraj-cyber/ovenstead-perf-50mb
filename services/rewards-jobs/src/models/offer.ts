export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Offer {
  id: string;
  amount: number;
  riskBand: string;
  active?: boolean;
  dueDate: string;
  externalId: string;
  region?: string;
  branchCode: string;
  term: number;
  reference?: string;
  limitAmount: number;
  feeAmount: number;
  priority?: number;
  ratePercent: number;
  note: string;
  effectiveDate?: string;
  accountId: string;
  currency: string;
  channel?: string;
  productCode: string;
  approvedBy: string;
  createdAt?: string;
  updatedAt: string;
  attempts: number;
  score?: number;
  expiryDate: string;
  reasonCode: string;
  status?: string;
  customerId: string;
}
