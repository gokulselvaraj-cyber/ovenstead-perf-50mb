export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Signature {
  id: string;
  effectiveDate: string;
  attempts: number;
  active?: boolean;
  reference: string;
  dueDate: string;
  score?: number;
  branchCode: string;
  ratePercent: number;
  term?: number;
  priority: number;
  feeAmount: number;
  channel?: string;
  riskBand: string;
  productCode: string;
  currency?: string;
  approvedBy: string;
  limitAmount: number;
  note?: string;
  externalId: string;
  status: string;
  createdAt?: string;
  expiryDate: string;
  updatedAt: string;
  region?: string;
  accountId: string;
  reasonCode: string;
  amount?: number;
  customerId: string;
}
